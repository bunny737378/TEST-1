package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class ubd {
    public static final ubd b = new ubd(mp4.q);
    public final List a;

    public ubd(List list) {
        list.getClass();
        this.a = list;
    }

    public final String a(String str) {
        Object objPrevious;
        List list = this.a;
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!edg.x0((String) ((k3b) objPrevious).q, str, true));
        k3b k3bVar = (k3b) objPrevious;
        if (k3bVar != null) {
            return (String) k3bVar.t;
        }
        return null;
    }
}
