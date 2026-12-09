package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class rna implements qa6 {
    public final /* synthetic */ pa6 c;

    public rna(pa6 pa6Var) {
        this.c = pa6Var;
    }

    @Override // defpackage.tcg
    public final Set a() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeMap treeMap = new TreeMap(comparator);
        pa6 pa6Var = this.c;
        int size = pa6Var.size();
        for (int i = 0; i < size; i++) {
            String strL = i53.l(pa6Var, i);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strL.toLowerCase(locale);
            lowerCase.getClass();
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(i53.n(pa6Var, i));
        }
        return treeMap.entrySet();
    }

    @Override // defpackage.tcg
    public final boolean c() {
        return true;
    }

    @Override // defpackage.tcg
    public final List d(String str) {
        str.getClass();
        List listD = this.c.d(str);
        if (listD.isEmpty()) {
            return null;
        }
        return listD;
    }

    @Override // defpackage.tcg
    public final Set names() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeSet treeSet = new TreeSet(comparator);
        pa6 pa6Var = this.c;
        int size = pa6Var.size();
        for (int i = 0; i < size; i++) {
            treeSet.add(i53.l(pa6Var, i));
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }
}
