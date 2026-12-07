/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <stdio.h>
#include <stdint.h>
char *getbytestr(uint8_t *uit,int arlen) {
  	char *strbuf=new char[arlen*3+1];
           int uitlen=0;
      for(int i=0;i<arlen;i++) {
	       uitlen+=sprintf(strbuf+uitlen," %02X",uit[i]);
	       }
	     return strbuf;
	     }
int DPGetEventLogCommand(int arg,uint8_t *command) {
        command[0]=4;
        *reinterpret_cast<int*>(command+1)=arg;
        command[5]=0;
        command[6]=0;
        return 0;
        }


int main() {
uint8_t command[7]{1,2,3,4,5,6,7};
DPGetEventLogCommand(21,command);
puts(getbytestr(command,7));

}
