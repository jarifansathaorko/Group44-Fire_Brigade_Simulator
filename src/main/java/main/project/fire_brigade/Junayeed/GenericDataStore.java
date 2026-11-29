package main.project.fire_brigade.Junayeed;

import java.io.*;
import java.util.ArrayList;

public class GenericDataStore<T extends Serializable> {
    private final String fileName;

    public GenericDataStore(String fileName) {
        this.fileName = fileName;
    }

    public void saveItem(T item) {
        try {
            File f = new File(fileName);
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new ObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(item);
            oos.close();
        } catch (Exception e) {
            //
        }
    }

    @SuppressWarnings("unchecked")
    public ArrayList<T> loadAll() {
        ArrayList<T> list = new ArrayList<T>();
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            File f = new File(fileName);
            if (!f.exists()) {
                return list;
            }
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while (true) {
                T item = (T) ois.readObject();
                list.add(item);
            }
        } catch (Exception e) {
            try {
                if (ois != null) {
                    ois.close();
                }
            } catch (Exception ex) {
                //
            }
        }
        return list;
    }
}