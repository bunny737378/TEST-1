package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s17 {
    public static final z1d a = new z1d("\\*\\*\\*(\\S(?:.*?\\S)?)\\*\\*\\*|\\*\\*(\\S(?:.*?\\S)?)\\*\\*|(?<!\\*)\\*(\\S(?:[^*\\n]*?\\S)?)\\*(?!\\*)|\\[([^\\]\\n]+)]\\(([^)\\s]+)\\)|~~(\\S(?:.*?\\S)?)~~|`([^`\\n]+)`");
    public static final z1d b = new z1d("(?m)^> ?");
    public static final f2g c = new f2g(0, 0, po5.A, new fo5(1), (io5) null, (gn5) null, (String) null, 0, (ge1) null, (f4h) null, (pd8) null, 0, (j0h) null, (wie) null, 65523);
    public static final a5h d = new a5h(new f2g(0, 0, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0, (ge1) null, (f4h) null, (pd8) null, 0, j0h.c, (wie) null, 61439), null, 14);

    public static final void a(z30 z30Var, String str) {
        q02 q02Var = new q02(z1d.b(a, str));
        int i = 0;
        while (q02Var.hasNext()) {
            ol8 ol8Var = (ol8) q02Var.next();
            z30Var.d(str.substring(i, ol8Var.b().q));
            nl8 nl8Var = ol8Var.c;
            kl8 kl8VarD = nl8Var.d(1);
            String str2 = kl8VarD != null ? kl8VarD.a : null;
            kl8 kl8VarD2 = nl8Var.d(2);
            String str3 = kl8VarD2 != null ? kl8VarD2.a : null;
            kl8 kl8VarD3 = nl8Var.d(3);
            String str4 = kl8VarD3 != null ? kl8VarD3.a : null;
            kl8 kl8VarD4 = nl8Var.d(6);
            String str5 = kl8VarD4 != null ? kl8VarD4.a : null;
            kl8 kl8VarD5 = nl8Var.d(7);
            String str6 = kl8VarD5 != null ? kl8VarD5.a : null;
            if (str2 != null) {
                int i2 = z30Var.i(c);
                try {
                    a(z30Var, str2);
                    z30Var.g(i2);
                } catch (Throwable th) {
                    z30Var.g(i2);
                    throw th;
                }
            } else if (str3 != null) {
                int i3 = z30Var.i(new f2g(0L, 0L, po5.A, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65531));
                try {
                    a(z30Var, str3);
                    z30Var.g(i3);
                } catch (Throwable th2) {
                    z30Var.g(i3);
                    throw th2;
                }
            } else if (str4 != null) {
                int i4 = z30Var.i(new f2g(0L, 0L, (po5) null, new fo5(1), (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65527));
                try {
                    a(z30Var, str4);
                    z30Var.g(i4);
                } catch (Throwable th3) {
                    z30Var.g(i4);
                    throw th3;
                }
            } else if (str5 != null) {
                int i5 = z30Var.i(new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.d, (wie) null, 61439));
                try {
                    a(z30Var, str5);
                    z30Var.g(i5);
                } catch (Throwable th4) {
                    z30Var.g(i5);
                    throw th4;
                }
            } else if (str6 != null) {
                int i6 = z30Var.i(new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, gn5.v, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65503));
                try {
                    z30Var.d(str6);
                    z30Var.g(i6);
                } catch (Throwable th5) {
                    z30Var.g(i6);
                    throw th5;
                }
            } else {
                kl8 kl8VarD6 = nl8Var.d(4);
                String str7 = kl8VarD6 != null ? kl8VarD6.a : null;
                if (str7 == null) {
                    str7 = "";
                }
                kl8 kl8VarD7 = nl8Var.d(5);
                String str8 = kl8VarD7 != null ? kl8VarD7.a : null;
                String str9 = str8 != null ? str8 : "";
                if (edg.E0(str9, "http://", true) || edg.E0(str9, "https://", true)) {
                    y30 y30Var = new y30(new ov7(str9, d, null), z30Var.q.length(), 0, null, 12);
                    ArrayList arrayList = z30Var.t;
                    arrayList.add(y30Var);
                    z30Var.u.add(y30Var);
                    int size = arrayList.size() - 1;
                    try {
                        z30Var.d(str7);
                        z30Var.g(size);
                    } catch (Throwable th6) {
                        z30Var.g(size);
                        throw th6;
                    }
                } else {
                    z30Var.d(str7);
                }
            }
            i = ol8Var.b().t + 1;
        }
        z30Var.d(str.substring(i));
    }

    public static final b40 b(String str) {
        str.getClass();
        z30 z30Var = new z30();
        a(z30Var, b.g(str, ""));
        return z30Var.j();
    }
}
