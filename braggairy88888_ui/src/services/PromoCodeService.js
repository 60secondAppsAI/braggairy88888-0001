import http from "../http-common"; 

class PromoCodeService {
  getAllPromoCodes(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/promoCode/promoCodes`, searchDTO);
  }
 

  get(promoCodeId) {
    return this.getRequest(`/promoCode/${promoCodeId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/promoCode?field=${matchData}`, null);
  }

  addPromoCode(data) {
    return http.post("/promoCode/addPromoCode", data);
  }

  update(data) {
  	return http.post("/promoCode/updatePromoCode", data);
  }
  
  uploadImage(data,promoCodeId) {
  	return http.postForm("/promoCode/uploadImage/"+promoCodeId, data);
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

export default new PromoCodeService();
