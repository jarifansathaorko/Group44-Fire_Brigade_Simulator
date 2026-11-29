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
            FileOutputStream fos;
            ObjectOutputStream oos;
            if (f.exists() && f.length() > 0) {
                fos = new FileOutputStream(f, true);
            }else {
                fos = new FileOutputStream(f);
            }
            oos = new ObjectOutputStream(fos);
            oos.writeObject(item);
            oos.close();
        } catch (Exception e) {
            //
        }
    }

    @SuppressWarnings("unchecked")
    public ArrayList<T> loadAll() {
        ArrayList<T> list = new ArrayList<T>();
        ObjectInputStream ois = null;
        try {
            File f = new File(fileName);
            if (!f.exists() || f.length() == 0) {
                return list;
            }
            FileInputStream fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while (true) {
                T item = (T) ois.readObject();
                list.add(item);
            }
        } catch (EOFException e) {

        }catch (Exception e) {
            e.printStackTrace();
            try {
                if (ois != null) {
                    ois.close();
                }
            } catch (Exception ignored) {
                //
            }
        }
        return list;
    }
}