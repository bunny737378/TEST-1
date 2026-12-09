package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ia0 {
    public static final List a;
    public static final ha0 b;
    public static final ArrayList c;

    static {
        List listO = bn1.O(new ha0("classic", true), new ha0("premiere", true), new ha0("noir", true), new ha0("golden_hour", false), new ha0("green_room", false), new ha0("afterglow", false), new ha0("popcorn", false), new ha0("late_show", false), new ha0("film_element", false), new ha0("straw_hat", false));
        a = listO;
        b = (ha0) ql2.K0(listO);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            ((ha0) obj).getClass();
            arrayList.add(obj);
        }
        c = arrayList;
    }

    public static ha0 a(String str) {
        Object next;
        Iterator it = a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ha0) next).a.equals(str));
        ha0 ha0Var = (ha0) next;
        return ha0Var == null ? b : ha0Var;
    }
}
