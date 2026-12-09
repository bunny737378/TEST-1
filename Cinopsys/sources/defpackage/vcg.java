package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class vcg implements tcg {
    public final boolean c;
    public final String[] d;
    public final List[] e;
    public final int f;
    public final int[] g;
    public final int[] h;

    public vcg(Map map, boolean z) {
        this.c = z;
        if (map.isEmpty()) {
            this.f = 0;
            this.d = new String[0];
            this.e = new List[0];
            this.g = new int[0];
            this.h = new int[0];
            return;
        }
        if (!z) {
            int size = map.size();
            this.f = size;
            this.d = new String[size];
            this.e = new List[size];
            int iS0 = s06.s0(size);
            int[] iArr = new int[iS0];
            for (int i = 0; i < iS0; i++) {
                iArr[i] = -1;
            }
            this.g = iArr;
            int i2 = this.f;
            int[] iArr2 = new int[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                iArr2[i3] = -1;
            }
            this.h = iArr2;
            int i4 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                this.d[i4] = str;
                List[] listArr = this.e;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i5 = 0; i5 < size2; i5++) {
                    arrayList.add((String) list.get(i5));
                }
                listArr[i4] = arrayList;
                int iF = f(str) & (iS0 - 1);
                int[] iArr3 = this.h;
                int[] iArr4 = this.g;
                iArr3[i4] = iArr4[iF];
                iArr4[iF] = i4;
                i4++;
            }
            return;
        }
        v02 v02Var = new v02();
        for (Map.Entry entry2 : map.entrySet()) {
            String str2 = (String) entry2.getKey();
            List list2 = (List) entry2.getValue();
            List list3 = (List) v02Var.get(str2);
            if (list3 != null) {
                v02Var.put(str2, ql2.f1(list3, list2));
            } else {
                v02Var.put(str2, list2);
            }
        }
        int i6 = v02Var.u;
        this.f = i6;
        this.d = new String[i6];
        this.e = new List[i6];
        int iS1 = s06.s0(i6);
        int[] iArr5 = new int[iS1];
        for (int i7 = 0; i7 < iS1; i7++) {
            iArr5[i7] = -1;
        }
        this.g = iArr5;
        int i8 = this.f;
        int[] iArr6 = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            iArr6[i9] = -1;
        }
        this.h = iArr6;
        int i10 = 0;
        for (Map.Entry entry3 : (r02) v02Var.entrySet()) {
            String str3 = (String) entry3.getKey();
            List list4 = (List) entry3.getValue();
            this.d[i10] = str3;
            List[] listArr2 = this.e;
            int size3 = list4.size();
            ArrayList arrayList2 = new ArrayList(size3);
            for (int i11 = 0; i11 < size3; i11++) {
                arrayList2.add((String) list4.get(i11));
            }
            listArr2[i10] = arrayList2;
            int iF2 = f(str3) & (iS1 - 1);
            int[] iArr7 = this.h;
            int[] iArr8 = this.g;
            iArr7[i10] = iArr8[iF2];
            iArr8[iF2] = i10;
            i10++;
        }
    }

    @Override // defpackage.tcg
    public final Set a() {
        int i = this.f;
        if (i == 0) {
            return tp4.q;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i2 = 0; i2 < i; i2++) {
            linkedHashSet.add(new dj8(this.d[i2], this.e[i2]));
        }
        return linkedHashSet;
    }

    @Override // defpackage.tcg
    public final void b(ut5 ut5Var) {
        for (int i = 0; i < this.f; i++) {
            ut5Var.p(this.d[i], this.e[i]);
        }
    }

    @Override // defpackage.tcg
    public final boolean c() {
        return this.c;
    }

    @Override // defpackage.tcg
    public final List d(String str) {
        str.getClass();
        return g(str);
    }

    @Override // defpackage.tcg
    public final String e(String str) {
        str.getClass();
        List listG = g(str);
        if (listG != null) {
            return (String) ql2.M0(listG);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tcg)) {
            return false;
        }
        tcg tcgVar = (tcg) obj;
        if (this.c != tcgVar.c()) {
            return false;
        }
        return a().equals(tcgVar.a());
    }

    public final int f(String str) {
        if (!this.c) {
            return str.hashCode();
        }
        int length = str.length();
        int lowerCase = 0;
        for (int i = 0; i < length; i++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i));
        }
        return lowerCase;
    }

    public final List g(String str) {
        if (this.f == 0) {
            return null;
        }
        int iF = f(str);
        int[] iArr = this.g;
        int i = iArr[iF & (iArr.length - 1)];
        while (i >= 0) {
            if (edg.x0(this.d[i], str, this.c)) {
                return this.e[i];
            }
            i = this.h[i];
        }
        return null;
    }

    public final int hashCode() {
        Set setA = a();
        return setA.hashCode() + (Boolean.hashCode(this.c) * 961);
    }

    @Override // defpackage.tcg
    public final boolean isEmpty() {
        return this.f == 0;
    }

    @Override // defpackage.tcg
    public final Set names() {
        int i = this.f;
        if (i == 0) {
            return tp4.q;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i2 = 0; i2 < i; i2++) {
            linkedHashSet.add(this.d[i2]);
        }
        return linkedHashSet;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StringValues(case=");
        sb.append(!this.c);
        sb.append(") ");
        sb.append(a());
        return sb.toString();
    }
}
