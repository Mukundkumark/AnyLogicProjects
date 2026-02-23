void event()
{/*ALCODESTART::1771736073738*/
traceln("secEvent");
variable++;
time = time();
collection.add(time);
/*ALCODEEND*/}

void eventMain()
{/*ALCODESTART::1771752517635*/
event.restart();
traceln("eventMain")
/*ALCODEEND*/}

