package progIITGF.dao;

import java.util.LinkedList;
import java.util.List;

    public abstract class DAO<T> {

        protected final LinkedList<T> dados;

        public DAO() {
            this.dados = new LinkedList<>();
        }

        public abstract void add(T t);

        public abstract List<T> getAll();
    }

