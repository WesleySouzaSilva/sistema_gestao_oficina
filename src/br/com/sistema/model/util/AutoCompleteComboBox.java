package br.com.sistema.model.util;

import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.ComboBox;
import javafx.util.StringConverter;

import java.util.List;
import java.util.function.Function;

public class AutoCompleteComboBox {

	public static <T> void enableAutoComplete(ComboBox<T> comboBox, List<T> items, Function<T, String> toStringFn) {

		comboBox.setEditable(true);

		comboBox.setConverter(new StringConverter<T>() {
			@Override
			public String toString(T object) {
				return object != null ? toStringFn.apply(object) : "";
			}

			@Override
			public T fromString(String string) {
				return items.stream().filter(item -> toStringFn.apply(item).equalsIgnoreCase(string)).findFirst()
						.orElse(null);
			}
		});

		FilteredList<T> filteredItems = new FilteredList<>(FXCollections.observableArrayList(items), p -> true);

		comboBox.setItems(filteredItems);

		comboBox.getEditor().textProperty().addListener((obs, oldText, newText) -> {

			// Evita filtro quando seleção muda o texto
			if (comboBox.getSelectionModel().getSelectedItem() != null
					&& newText.equals(toStringFn.apply(comboBox.getSelectionModel().getSelectedItem()))) {
				return;
			}

			filteredItems.setPredicate(item -> {
				if (newText == null || newText.isEmpty()) {
					return true;
				}
				return toStringFn.apply(item).toLowerCase().contains(newText.toLowerCase());
			});

			if (!comboBox.isShowing()) {
				comboBox.show();
			}
		});
	}
}
