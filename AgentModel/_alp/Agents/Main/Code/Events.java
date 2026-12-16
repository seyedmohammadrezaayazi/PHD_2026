void event()
{/*ALCODESTART::1797441154260*/
Human h=add_humans();
	h.jumpTo(nodeStart);
	if(h.ehtemal()){
		h.moveTo(bank);
	}else{
		h.moveTo(store);
	}
/*ALCODEEND*/}

