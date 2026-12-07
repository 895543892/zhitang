/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
struct ByteArray {
jsize len;
jbyte  *bytes;
ByteArray(jsize len): len(len),bytes(new jbyte[len]()){
LOGGER("ByteArray(%d)\n",len);
}
ByteArray(ByteArray &&in): len(in.len),bytes(in.bytes){
	in.bytes=nullptr;
	in.len=0;
		LOGGER("ByteArray(&&%d)\n",len);
	}
ByteArray(const ByteArray &in): len(in.len),bytes(new jbyte[len]){
	memcpy(bytes,in.data(),len);
	LOGGER("ByteArray(&&%d)\n",len);
	}
template <typename T,  std::size_t  N> ByteArray(const std::array<T,N> &ar): ByteArray(N*sizeof(T)) {
	memcpy(bytes,ar.data(),len);
	}
/*ByteArray(std::array<T,N> &&ar): bytes(reinterpret_cast<jbyte *>(ar.data())), len(N) {
	}
	*/
static ByteArray *readfile(const char name[]) ;
jsize length() const {return len;}
~ByteArray() {
	delete[] bytes;
	}
jbyte *data() {return bytes;}
const jbyte *data() const {return bytes;}
operator jbyteArray() {return (jbyteArray)this;}
operator jbyte*() {return bytes;}
};
ByteArray *ByteArray::readfile(const char name[]) {
	struct stat st;
	if(stat(name,&st)==-1) {
		return nullptr;
		}
	ByteArray *ar= new ByteArray(st.st_size);
	if(::readfile(name,ar->bytes,ar->len) )
		return ar;
	delete ar;
	return nullptr;
	}
