/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
com 
offset len
datanr
dateel: 
filename
namelen
name
data



bool senddata(crypt_t *pass,const int sock,const std::vector<subdata>&data,const std::string_view naar) {
	if(data.size()==0)
		return true;
	const int elnr= data.size();
	const int namelen=naar.size();
	int buflen=sizeof(datel)*elnr+namelen+sizeof(fileonce_t);
	for(auto &el:data) {
		buflen+=el.datalen;	
		}
	std::unique_ptr<senddata_t[],ardeleter<4,senddata_t>> destructptr(new(std::align_val_t(4)) senddata_t[buflen],ardeleter<4,senddata_t>());
	senddata_t *buf=destructptr.get();
	fileonce_t *stru=reinterpret_cast<fileonce_t*>(buf);
	stru->namelen=namelen;
	stru->nr=elnr;
	senddata_t *ptr=reinterpret_cast<sendata_t  *>(stru->gegs+elnr);
	memcpy(ptr,naar.data(),namelen);
	ptr[namelen]='\0';
	ptr+=(namelen+1);
	datel *datar=stru->gegs;
	for(int i=0;i<elnr;i++) {
		const subdata &el=data[i];
		datar[i]={el.offset,el.datalen};
		memcpy(ptr,el.data,el.datalen);
		ptr+=el.datalen;
		}
	stru->totlen=buflen;	
	return sendcommand(pass,sock,buf,buflen);
	}
