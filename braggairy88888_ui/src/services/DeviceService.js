import http from "../http-common"; 

class DeviceService {
  getAllDevices(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/device/devices`, searchDTO);
  }
 

  get(deviceId) {
    return this.getRequest(`/device/${deviceId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/device?field=${matchData}`, null);
  }

  addDevice(data) {
    return http.post("/device/addDevice", data);
  }

  update(data) {
  	return http.post("/device/updateDevice", data);
  }
  
  uploadImage(data,deviceId) {
  	return http.postForm("/device/uploadImage/"+deviceId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new DeviceService();
