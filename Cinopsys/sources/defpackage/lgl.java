package defpackage;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class lgl {
    public final int[] a;
    public final jgl b;
    public jgl c;
    public int d;
    public int e;
    public int f;

    public lgl(int[] iArr) {
        this.a = iArr;
        jgl jglVar = new jgl(-1, -1);
        this.b = jglVar;
        this.c = jglVar;
    }

    public static lgl a(int[] iArr) {
        jgl jglVar;
        lgl lglVar = new lgl(iArr);
        for (int i = 0; i < iArr.length; i++) {
            lglVar.f++;
            int[] iArr2 = lglVar.a;
            int i2 = iArr2[i];
            while (true) {
                jgl jglVar2 = null;
                while (true) {
                    if (lglVar.f <= 0) {
                        break;
                    }
                    int i3 = lglVar.e;
                    jglVar = lglVar.c;
                    if (i3 == 0) {
                        break;
                    }
                    int i4 = ((jgl) jglVar.d.get(Integer.valueOf(iArr2[lglVar.d]))).a;
                    int i5 = lglVar.e;
                    if (iArr2[i4 + i5] == i2) {
                        if (jglVar2 != null) {
                            jglVar2.c = lglVar.c;
                        }
                        lglVar.e = i5 + 1;
                        lglVar.b();
                        break;
                    }
                    jgl jglVar3 = (jgl) lglVar.c.d.get(Integer.valueOf(iArr2[lglVar.d]));
                    int i6 = jglVar3.a;
                    jgl jglVar4 = new jgl(i6, (lglVar.e + i6) - 1);
                    lglVar.c.d.put(Integer.valueOf(iArr2[lglVar.d]), jglVar4);
                    int i7 = jglVar4.b + 1;
                    Integer numValueOf = Integer.valueOf(iArr2[i7]);
                    HashMap map = jglVar4.d;
                    map.put(numValueOf, jglVar3);
                    jglVar3.a = i7;
                    if (jglVar2 != null) {
                        jglVar2.c = jglVar4;
                    }
                    map.put(Integer.valueOf(i2), new jgl(i, 1073741824));
                    lglVar.f--;
                    lglVar.c();
                    jglVar2 = jglVar4;
                }
                HashMap map2 = jglVar.d;
                Integer numValueOf2 = Integer.valueOf(i2);
                if (map2.containsKey(numValueOf2)) {
                    if (jglVar2 != null) {
                        jglVar2.c = lglVar.c;
                    }
                    lglVar.d = i;
                    lglVar.e++;
                    lglVar.b();
                    break;
                }
                lglVar.c.d.put(numValueOf2, new jgl(i, 1073741824));
                if (jglVar2 != null) {
                    jglVar2.c = lglVar.c;
                }
                lglVar.f--;
                lglVar.c();
            }
        }
        return lglVar;
    }

    public final void b() {
        if (this.e == 0) {
            return;
        }
        HashMap map = this.c.d;
        int i = this.d;
        int[] iArr = this.a;
        jgl jglVar = (jgl) map.get(Integer.valueOf(iArr[i]));
        while (true) {
            int i2 = (jglVar.b - jglVar.a) + 1;
            int i3 = this.e;
            if (i2 > i3) {
                return;
            }
            int i4 = this.d + i2;
            this.d = i4;
            this.c = jglVar;
            int i5 = i3 - i2;
            this.e = i5;
            if (i5 > 0) {
                jglVar = (jgl) jglVar.d.get(Integer.valueOf(iArr[i4]));
            }
        }
    }

    public final void c() {
        jgl jglVar = this.c.c;
        if (jglVar != null) {
            this.c = jglVar;
        } else {
            this.c = this.b;
            int i = this.e;
            if (i > 0) {
                this.e = i - 1;
            }
            if (this.f > 0) {
                this.d++;
            }
        }
        b();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005f  */
    public final kgl d() {
        int i;
        int i2;
        igl iglVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        jgl jglVar = this.b;
        int i3 = 0;
        igl iglVar2 = new igl(jglVar, 0, -1, -1);
        arrayDeque.push(iglVar2);
        while (!arrayDeque.isEmpty()) {
            igl iglVar3 = (igl) arrayDeque.pop();
            for (jgl jglVar2 : iglVar3.d.d.values()) {
                int i4 = iglVar3.b;
                int i5 = iglVar3.c;
                int i6 = jglVar2.a;
                int i7 = jglVar2.b;
                if (f(i4, i5, i6, i7)) {
                    iglVar = new igl(jglVar2, iglVar3.a + 1, i4, i5);
                } else {
                    if (jglVar2.d.isEmpty()) {
                        int i8 = jglVar2.a;
                        if (f(i4, i5, i8, (i8 + i5) - i4)) {
                            iglVar = new igl(jglVar2, iglVar3.a + 1, i4, i5);
                        }
                    }
                    iglVar = new igl(jglVar2, 1, jglVar2.a, i7);
                }
                if (iglVar2.a < iglVar.a) {
                    iglVar2 = iglVar;
                }
                arrayDeque.push(iglVar);
            }
        }
        int i9 = iglVar2.c + 1;
        int[] iArr = this.a;
        int iMin = Math.min(iArr.length, i9);
        loop2: while (true) {
            i = iglVar2.b;
            i2 = iMin - i;
            jglVar = (jgl) jglVar.d.get(Integer.valueOf(iArr[(i3 % i2) + i]));
            if (jglVar == null) {
                break;
            }
            for (int i10 = jglVar.a; i10 < jglVar.b + 1 && i10 < iArr.length; i10++) {
                if (iArr[(i3 % i2) + i] != iArr[i10]) {
                    break loop2;
                }
                i3++;
            }
        }
        return new kgl(i, iMin, i3 / i2);
    }

    public final void e(jgl jglVar, StringBuilder sb) {
        for (jgl jglVar2 : jglVar.d.values()) {
            sb.append("  ");
            sb.append(jglVar);
            sb.append(" -> ");
            sb.append(jglVar2);
            sb.append(" [label=\"");
            int i = jglVar2.a;
            int i2 = jglVar2.b + 1;
            int[] iArr = this.a;
            sb.append(Arrays.toString(Arrays.copyOfRange(iArr, i, Math.min(iArr.length, i2))));
            sb.append("\"]\n");
            e(jglVar2, sb);
        }
    }

    public final boolean f(int i, int i2, int i3, int i4) {
        if (i < 0 || i3 < 0) {
            return false;
        }
        int[] iArr = this.a;
        int length = iArr.length;
        int iMin = Math.min(length, i2);
        if (iMin - i != Math.min(length, i4) - i3) {
            return false;
        }
        for (int i5 = i; i5 <= iMin; i5++) {
            if (iArr[i5] != iArr[(i3 + i5) - i]) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("digraph {\n");
        e(this.b, sb);
        sb.append('}');
        return sb.toString();
    }
}
