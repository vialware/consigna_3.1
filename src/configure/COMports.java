package configure;

public class COMports {
	
	
	private String puerta;
	
	public static String PORT1= "COM3";//"COM5";
	public static String PORT2= "COM4";
	public static String PORT3= "COM5";
	public static String PORT4= "COM6";
	public static String PORT5= "COM7";
	public static String PORT6= "COM8";
	
	public static String IMPR1="";
	public static String IMPR2="";
	
	public static String PORT_SCANNER1="COM10";
	public static String PORT_SCANNER2="";
	
	
	

	public COMports() {
		super();
		// TODO Auto-generated constructor stub
	}

	public COMports(String puerta) {
		super();
		this.puerta = puerta;
	}

	public String getPuerta() {
		return puerta;
	}

	public void setPuerta(String puerta) {
		this.puerta = puerta;
	}
	
	public OUT selectPuerta(String puerta){
	
		OUT out = null;
		
		if (puerta.equals("01")){

			out = new OUT(Configure.port_1,Configure.slot_1);
			return out;
		}
		
		if (puerta.equals("02")){

			out = new OUT(Configure.port_2,Configure.slot_2);
			return out;
		}
		
		if (puerta.equals("03")){

			out = new OUT(Configure.port_3,Configure.slot_3);
			return out;
		}
		
		if (puerta.equals("04")){
			
			out = new OUT(Configure.port_4,Configure.slot_4);
			return out;
		}
		
		if (puerta.equals("05")){
			
			out = new OUT(Configure.port_5,Configure.slot_5);
			return out;
		}
		
		if (puerta.equals("06")){
			
			out = new OUT(Configure.port_6,Configure.slot_6);
			return out;
		}
		
		if (puerta.equals("07")){
			
			out = new OUT(Configure.port_7,Configure.slot_7);
			return out;
		}
		
		if (puerta.equals("08")){
			
			out = new OUT(Configure.port_8,Configure.slot_8);
			return out;
		}
		
		if (puerta.equals("09")){
			
			out = new OUT(Configure.port_9,Configure.slot_9);
			return out;
		}
		
		if (puerta.equals("10")){
			
			out = new OUT(Configure.port_10,Configure.slot_10);
			return out;
		}
		
		if (puerta.equals("11")){
			
			out = new OUT(Configure.port_11,Configure.slot_11);
			return out;
		}
		
		if (puerta.equals("12")){
			
			out = new OUT(Configure.port_12,Configure.slot_12);
			return out;
		}
		
		if (puerta.equals("13")){
			
			out = new OUT(Configure.port_13,Configure.slot_13);
			return out;
		}
		
		if (puerta.equals("14")){
			
			out = new OUT(Configure.port_14,Configure.slot_14);
			return out;
		}
		
		if (puerta.equals("15")){
			
			out = new OUT(Configure.port_15,Configure.slot_15);
			return out;
		}
		
		if (puerta.equals("16")){
			
			out = new OUT(Configure.port_16,Configure.slot_16);
			return out;
				
		}
		
		if (puerta.equals("17")){
			
			out = new OUT(Configure.port_17,Configure.slot_17);
			return out;
		}
		
		if (puerta.equals("18")){
			
			out = new OUT(Configure.port_18,Configure.slot_18);
			return out;
		}
		
		if (puerta.equals("19")){
			
			out = new OUT(Configure.port_19,Configure.slot_19);
			return out;
		}
		
		if (puerta.equals("20")){
			
			out = new OUT(Configure.port_20,Configure.slot_20);
			return out;
		}
		
		if (puerta.equals("21")){
			
			out = new OUT(Configure.port_21,Configure.slot_21);
			return out;
		}
		
		if (puerta.equals("22")){
			
			out = new OUT(Configure.port_22,Configure.slot_22);
			return out;
		}
		
		if (puerta.equals("23")){
			
			out = new OUT(Configure.port_23,Configure.slot_23);
			return out;
		}
		
		if (puerta.equals("24")){
			
			out = new OUT(Configure.port_24,Configure.slot_24);
			return out;
		}	
		
		if (puerta.equals("25")){
			
			out = new OUT(Configure.port_25,Configure.slot_25);
			return out;
		}
		
		if (puerta.equals("26")){
			
			out = new OUT(Configure.port_26,Configure.slot_26);
			return out;
		}
		
		if (puerta.equals("27")){
			
			out = new OUT(Configure.port_27,Configure.slot_27);
			return out;
		}
		
		if (puerta.equals("28")){
			
			out = new OUT(Configure.port_28,Configure.slot_28);
			return out;
		}
		
		if (puerta.equals("29")){
			
			out = new OUT(Configure.port_29,Configure.slot_29);
			return out;
		}
		
		if (puerta.equals("30")){
			
			out = new OUT(Configure.port_30,Configure.slot_30);
			return out;
		}
		if (puerta.equals("31")){
			
			out = new OUT(Configure.port_31,Configure.slot_31);
			return out;
		}
		
		if (puerta.equals("32")){
			
			out = new OUT(Configure.port_32,Configure.slot_32);
			return out;
		}
		
		if (puerta.equals("33")){
			
			out = new OUT(Configure.port_33,Configure.slot_33);
			return out;
		}
		
		if (puerta.equals("34")){
			
			out = new OUT(Configure.port_34,Configure.slot_34);
			return out;
		}
		
		if (puerta.equals("35")){
			
			out = new OUT(Configure.port_35,Configure.slot_35);
			return out;
		}
		
		if (puerta.equals("36")){
			
			out = new OUT(Configure.port_36,Configure.slot_36);
			return out;
		}
		
		if (puerta.equals("37")){
			
			out = new OUT(Configure.port_37,Configure.slot_37);
			return out;
		}
		
		if (puerta.equals("38")){
			
			out = new OUT(Configure.port_38,Configure.slot_38);
			return out;
		}
		
		if (puerta.equals("39")){
			
			out = new OUT(Configure.port_39,Configure.slot_39);
			return out;
		}
		
		if (puerta.equals("40")){
			
			out = new OUT(Configure.port_40,Configure.slot_40);
			return out;
		}
		
		if (puerta.equals("41")){
			
			out = new OUT(Configure.port_41,Configure.slot_41);
			return out;
		}
		
		if (puerta.equals("42")){
			
			out = new OUT(Configure.port_42,Configure.slot_42);
			return out;
		}
		
		if (puerta.equals("43")){
			
			out = new OUT(Configure.port_43,Configure.slot_43);
			return out;
		}
		
		if (puerta.equals("44")){
			
			out = new OUT(Configure.port_44,Configure.slot_44);
			return out;
		}
		
		if (puerta.equals("45")){
			
			out = new OUT(Configure.port_45,Configure.slot_45);
			return out;
		}
		
		if (puerta.equals("46")){
			
			out = new OUT(Configure.port_46,Configure.slot_46);
			return out;
				
		}
		
		if (puerta.equals("47")){
			
			out = new OUT(Configure.port_47,Configure.slot_47);
			return out;
		}
		
		if (puerta.equals("48")){
			
			out = new OUT(Configure.port_48,Configure.slot_48);
			return out;
		}
		
		if (puerta.equals("49")){
			
			out = new OUT(Configure.port_49,Configure.slot_49);
			return out;
		}
		
		if (puerta.equals("50")){
			
			out = new OUT(Configure.port_50,Configure.slot_50);
			return out;
		}

	
		if (puerta.equals("51")){
		
			out = new OUT(Configure.port_51,Configure.slot_51);
			return out;
		}
	
		if (puerta.equals("52")){
		
			out = new OUT(Configure.port_52,Configure.slot_52);
			return out;
	
		}
	
		if (puerta.equals("53")){
		
			out = new OUT(Configure.port_53,Configure.slot_53);
			return out;
		}
	
		if (puerta.equals("54")){
		
			out = new OUT(Configure.port_54,Configure.slot_54);
			return out;
		}
	
		if (puerta.equals("55")){
		
			out = new OUT(Configure.port_55,Configure.slot_55);
			return out;
		}
	
		if (puerta.equals("56")){
		
			out = new OUT(Configure.port_56,Configure.slot_56);
			return out;
		}
	
		if (puerta.equals("57")){
		
			out = new OUT(Configure.port_57,Configure.slot_57);
			return out;
		}
	
		if (puerta.equals("58")){
		
			out = new OUT(Configure.port_58,Configure.slot_58);
			return out;
		}
	
		if (puerta.equals("59")){
		
			out = new OUT(Configure.port_59,Configure.slot_59);
			return out;
		}
	
		if (puerta.equals("60")){
		
			out = new OUT(Configure.port_60,Configure.slot_60);
			return out;
		}
	
		if (puerta.equals("61")){
		
			out = new OUT(Configure.port_61,Configure.slot_61);
			return out;
		}
	
		if (puerta.equals("62")){
		
			out = new OUT(Configure.port_62,Configure.slot_62);
			return out;
		}
		
		if (puerta.equals("63")){
			
			out = new OUT(Configure.port_63,Configure.slot_63);
			return out;		
		}
	
		if (puerta.equals("64")){
		
			out = new OUT(Configure.port_64,Configure.slot_64);
			return out;
		}
	
		if (puerta.equals("65")){
		
			out = new OUT(Configure.port_65,Configure.slot_65);
			return out;
		}
	
		if (puerta.equals("66")){
		
			out = new OUT(Configure.port_66,Configure.slot_66);
			return out;
		}
	
		if (puerta.equals("67")){
		
			out = new OUT(Configure.port_67,Configure.slot_67);
			return out;
		}
	
		if (puerta.equals("68")){
		
			out = new OUT(Configure.port_68,Configure.slot_68);
			return out;
			
		}
	
		if (puerta.equals("69")){
		
			out = new OUT(Configure.port_69,Configure.slot_69);
			return out;
		}
	
		if (puerta.equals("70")){
		
			out = new OUT(Configure.port_70,Configure.slot_70);
			return out;
		}

		return out;
	}

}
