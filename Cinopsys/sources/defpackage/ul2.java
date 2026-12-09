package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ul2 extends tl2 {
    public static void v0(List list) {
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static void w0(List list, Comparator comparator) {
        list.getClass();
        comparator.getClass();
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
