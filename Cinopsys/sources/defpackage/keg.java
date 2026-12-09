package defpackage;

import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes.dex */
public final class keg extends Observable {
    public final ArrayList a = new ArrayList();

    public keg() {
        addObserver(new Observer() { // from class: jeg
            @Override // java.util.Observer
            public final void update(Observable observable, Object obj) {
                keg kegVar = this.a;
                observable.getClass();
                synchronized (kegVar) {
                    ArrayList arrayList = kegVar.a;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        ((et5) obj2).b();
                    }
                    kegVar.a.clear();
                }
            }
        });
    }
}
