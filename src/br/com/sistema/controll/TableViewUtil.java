package br.com.sistema.controll;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.paint.Color;

public class TableViewUtil {

//	// Configurar coluna Valor Compra
//	public static void configurarColunaValorCompra(TableColumn<Estoque, String> coluna) {
//		coluna.setCellFactory(column -> {
//			return new TableCell<Estoque, String>() {
//				@Override
//				protected void updateItem(String item, boolean empty) {
//					super.updateItem(item, empty);
//					if (item == null || empty) {
//						setText(null);
//						setStyle("");
//					} else {
//						setText(item);
//						setStyle("-fx-alignment: CENTER;");
//						if (item.isEmpty()) {
//							setTextFill(Color.BLACK);
//						} else {
//							setTextFill(Color.RED);
//						}
//					}
//				}
//			};
//		});
//
//	}

	
	public static <T> void configurarColunaFechamento(TableColumn<T, String> coluna) {
	    coluna.setCellFactory(column -> new TableCell<T, String>() {
	        @Override
	        protected void updateItem(String item, boolean empty) {
	            super.updateItem(item, empty);
	            if (item == null || empty) {
	                setText(null);
	                setStyle("");
	            } else {
	                setText(item);
	                setStyle("-fx-alignment: CENTER;");

	                // Regras de cor
	                if (item.trim().isEmpty()) {
	                    setTextFill(Color.BLACK);
	                } else {
	                    setTextFill(Color.BLUE);
	                }
	            }
	        }
	    });
	}

	public static <T> void configurarColunaValor(TableColumn<T, String> coluna, String status) {
		coluna.setCellFactory(column -> new TableCell<T, String>() {
			@Override
			protected void updateItem(String item, boolean empty) {
				super.updateItem(item, empty);
				if (item == null || empty) {
					setText(null);
					setStyle("");
				} else {
					setText(item);
					setStyle("-fx-alignment: CENTER;");

					if (status != null) {
						switch (status.toUpperCase()) {
						case "PAGO":
							setTextFill(Color.GREEN);
							break;
						case "TOTAL":
							setTextFill(Color.BLACK);
							setStyle("-fx-alignment: CENTER; -fx-font-weight: bold;");
							break;
						case "PENDENTE":
							setTextFill(Color.RED);
							break;
						default:
							setTextFill(Color.BLACK);
							break;
						}
					}
				}
			}
		});
	}
	
	public static <T> void configurarColunaData(TableColumn<T, String> coluna) {
	    coluna.setCellFactory(column -> new TableCell<T, String>() {
	        @Override
	        protected void updateItem(String item, boolean empty) {
	            super.updateItem(item, empty);
	            if (item == null || empty) {
	                setText(null);
	                setStyle("");
	            } else {
	                setText(item);
	                setStyle("-fx-alignment: CENTER;");

	                try {
	                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	                    LocalDate data = LocalDate.parse(item, formatter);

	                    if (data.isBefore(LocalDate.now())) {
	                        setTextFill(Color.RED); // vencido
	                    } else {
	                        setTextFill(Color.BLACK); // padrão
	                    }
	                } catch (Exception e) {
	                    setTextFill(Color.BLACK); // se não conseguir converter
	                }
	            }
	        }
	    });
	}
	
	public static <T> void configurarColunaValor(TableColumn<T, BigDecimal> coluna, Color cor) {
	    coluna.setCellFactory(column -> new TableCell<T, BigDecimal>() {
	        @Override
	        protected void updateItem(BigDecimal item, boolean empty) {
	            super.updateItem(item, empty);
	            if (item == null || empty) {
	                setText(null);
	                setStyle("");
	            } else {
	                NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
	                setText(nf.format(item));
	                setStyle("-fx-alignment: CENTER;");
	                setTextFill(cor); // usa a cor passada como parâmetro
	            }
	        }
	    });
	}
	
	public static <T> void configurarColunaStatus(TableColumn<T, String> coluna) {
	    coluna.setCellFactory(column -> new TableCell<T, String>() {
	        @Override
	        protected void updateItem(String item, boolean empty) {
	            super.updateItem(item, empty);
	            if (item == null || empty) {
	                setText(null);
	                setStyle("");
	            } else {
	                setText(item);
	                setStyle("-fx-alignment: CENTER;");

	                if (item.equalsIgnoreCase("PENDENTE")) {
	                    setTextFill(Color.RED);
	                } else if (item.equalsIgnoreCase("PAGO")) {
	                    setTextFill(Color.GREEN);
	                } else {
	                    setTextFill(Color.BLACK);
	                }
	            }
	        }
	    });
	}

	

}
