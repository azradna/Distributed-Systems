import xmlrpc.client
from datetime import datetime, timedelta
SERVER_IP = "127.0.0.1"
PORT = 8000
client = xmlrpc.client.ServerProxy(
    f"http://{SERVER_IP}:{PORT}",
    allow_none=True
)
def send_request(dob):
    # Generate intentionally incorrect future time
    client_time = (
        datetime.now() + timedelta(days=1)
    ).isoformat(timespec="seconds")
    print("\nSending request with incorrect time...")
    print("Client Time:", client_time)
    while True:
        response = client.process_request(client_time, dob)
        if response["status"] == "INVALID":
            print("\nSERVER NOTIFICATION:")
            print(response["message"])
            print("Correct Server Time:", response["server_time"])
            # Update client timestamp
            client_time = response["server_time"]
            print("\nClient time updated successfully!")
            print("Resending request...")
        elif response["status"] == "SUCCESS":
            print("\nREQUEST SUCCESSFUL")
            print("Final Result:", response["result"])
            break
        else:
            print("\nREQUEST FAILED")
            print(response["message"])
            break
print("RPC CLIENT")
dob = input("Enter Date of Birth (YYYY-MM-DD): ")
send_request(dob)