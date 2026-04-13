from flask import Flask, jsonify, request

app = Flask(__name__)

@app.route('/workshop/api/shop/orders/all', methods=['GET'])
def get_all_orders():
    return jsonify([])

@app.route('/community/api/v2/coupon/validate-coupon', methods=['GET'])
def validate_coupon():
    return jsonify({})

@app.route('/identity/api/v2/user/dashboard', methods=['GET'])
def user_dashboard():
    return jsonify({})

@app.route('/identity/api/v2/vehicle/<vehicleId>/location', methods=['GET'])
def vehicle_location(vehicleId):
    return jsonify({})

@app.route('/identity/privacy/user_agent', methods=['GET'])
def user_agent():
    return jsonify({})

@app.route('/workshop/api/mechanic/mechanic_report', methods=['GET'])
def mechanic_report():
    return jsonify({})

@app.route('/workshop/api/shop/orders/<token>', methods=['GET'])
def get_order(token):
    return jsonify({})

@app.route('/workshop/api/merchant/contact_mechanic', methods=['POST'])
def contact_mechanic():
    return jsonify({})

@app.route('/identity/api/v1/admin/users/find', methods=['GET'])
def find_users():
    return jsonify([])

@app.route('/identity/api/v2/user/videos/list_sample_videos', methods=['GET'])
def list_sample_videos():
    return jsonify([])

if __name__ == '__main__':
    app.run()
