package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class pa6 implements Iterable, zc7 {
    public static final pa6 t = new pa6(new String[0]);
    public final String[] q;

    public pa6(String[] strArr) {
        strArr.getClass();
        this.q = strArr;
    }

    public final String b(String str) {
        String[] strArr = this.q;
        strArr.getClass();
        int length = strArr.length - 2;
        int iD = ul8.D(length, 0, -2);
        if (iD > length) {
            return null;
        }
        while (!str.equalsIgnoreCase(strArr[length])) {
            if (length == iD) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final List d(String str) {
        str.getClass();
        int size = size();
        List listUnmodifiableList = null;
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(i53.l(this, i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(i53.n(this, i));
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        }
        return listUnmodifiableList == null ? mp4.q : listUnmodifiableList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pa6) {
            return Arrays.equals(this.q, ((pa6) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.q);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        k3b[] k3bVarArr = new k3b[size];
        for (int i = 0; i < size; i++) {
            k3bVarArr[i] = new k3b(i53.l(this, i), i53.n(this, i));
        }
        return new g2(k3bVarArr);
    }

    public final int size() {
        return this.q.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strL = i53.l(this, i);
            String strN = i53.n(this, i);
            sb.append(strL);
            sb.append(": ");
            if (mhk.m(strL)) {
                strN = "██";
            }
            sb.append(strN);
            sb.append("\n");
        }
        return sb.toString();
    }
}
