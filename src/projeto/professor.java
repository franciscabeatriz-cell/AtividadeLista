package projeto;

import java.text.SimpleDateFormat;

public class professor extends usuario {
    private long siape;
    private int cargaHoraria;
	private Object sc;

    System.out.print("Data de nascimento (ddMMyyyy): ");
    String entrada = sc.nextLine();
    String dataStr = entrada.substring(0,2) + "/" + entrada.substring(2,4) + "/" + entrada.substring(4);
    Date data = new SimpleDateFormat("dd/MM/yyyy").parse(dataStr);
    p.setDataDeNascimento(data);
    
    public long getSiape() { return siape; }
    public void setSiape(long siape) { this.siape = siape; }

    public int getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(int cargaHoraria) { this.cargaHoraria = cargaHoraria; }
}
