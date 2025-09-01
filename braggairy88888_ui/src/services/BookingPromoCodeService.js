import http from "../http-common"; 

class BookingPromoCodeService {
  getAllBookingPromoCodes(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/bookingPromoCode/bookingPromoCodes`, searchDTO);
  }
 

  get(bookingPromoCodeId) {
    return this.getRequest(`/bookingPromoCode/${bookingPromoCodeId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/bookingPromoCode?field=${matchData}`, null);
  }

  addBookingPromoCode(data) {
    return http.post("/bookingPromoCode/addBookingPromoCode", data);
  }

  update(data) {
  	return http.post("/bookingPromoCode/updateBookingPromoCode", data);
  }
  
  uploadImage(data,bookingPromoCodeId) {
  	return http.postForm("/bookingPromoCode/uploadImage/"+bookingPromoCodeId, data);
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

export default new BookingPromoCodeService();
