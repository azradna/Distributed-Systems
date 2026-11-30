from xmlrpc.server import SimpleXMLRPCServer
from datetime import datetime, date
HOST = "0.0.0.0"
PORT = 8000
TIME_TOLERANCE = 5
def process_request(client_time, dob):
    try:
        received_time = datetime.fromisoformat(client_time)
    except ValueError:
        return {
            "status": "INVALID",
            "message": "Invalid system time format",
            "server_time": datetime.now().isoformat(timespec="seconds")
        }
    server_time = datetime.now()
    difference = (server_time - received_time).total_seconds()
    if received_time > server_time or abs(difference) > TIME_TOLERANCE:
        correct_time = server_time.isoformat(timespec="seconds")
        print("\nRequest rejected!")
        print("Client Time:", client_time)
        print("Server Time:", correct_time)
        return {
            "status": "INVALID",
            "message": "System time is incorrect!",
            "server_time": correct_time
        }
    try:
        birth_date = date.fromisoformat(dob)
        today = date.today()
        if birth_date > today:
            return {
                "status": "ERROR",
                "message": "Date of birth cannot be in the future."
            }
        age = today.year - birth_date.year
        if (today.month, today.day) < (birth_date.month, birth_date.day):
            age -= 1
        result = f"Age is {age} years"
    except ValueError:
        return {
            "status": "ERROR",
            "message": "Invalid date format"
        }
    print("\nTime validated successfully!")
    print("Executing age calculation...")
    print("Result:", result)

    return {
        "status": "SUCCESS",
        "result": result
    }
server = SimpleXMLRPCServer(
    (HOST, PORT),
    allow_none=True,
    logRequests=False
)
server.register_function(process_request, "process_request")
print("RPC SERVER STARTED")
print("Waiting for client requests...")
try:
    server.serve_forever()
except KeyboardInterrupt:
    print("Server stopped.")
finally:
    server.server_close()