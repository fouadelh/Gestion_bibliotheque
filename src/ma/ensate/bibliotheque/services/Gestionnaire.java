package ma.ensate.bibliotheque.services;

import java.util.ArrayList;

public class Gestionnaire<T> {
    private ArrayList<T> elements;

    public Gestionnaire() {
        elements = new ArrayList<>();
    }

    public void ajouter(T element) {
        elements.add(element);
    }

    public void supprimer(T element) {
        elements.remove(element);
    }

    public ArrayList<T> getElements() {
        return elements;
    }

    public T rechercher(int index) {
        if (index >= 0 && index < elements.size()) {
            return elements.get(index);
        }
        return null;
    }

    public int taille() {
        return elements.size();
    }
}