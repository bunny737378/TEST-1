package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class gx5 {
    public final hf7 a;
    public final i9a b;
    public final hg7 c;
    public final String d;
    public k3b e;

    public gx5(hf7 hf7Var, i9a i9aVar, hg7 hg7Var) {
        hf7Var.getClass();
        i9aVar.getClass();
        hg7Var.getClass();
        this.a = hf7Var;
        this.b = i9aVar;
        this.c = hg7Var;
        this.d = bn1.Y().toString();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        dx5 dx5Var;
        String str;
        qw5 qw5Var;
        String str2;
        String str3;
        if (la3Var instanceof dx5) {
            dx5Var = (dx5) la3Var;
            int i = dx5Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                dx5Var.y = i - Integer.MIN_VALUE;
            } else {
                dx5Var = new dx5(this, la3Var);
            }
        } else {
            dx5Var = new dx5(this, la3Var);
        }
        Object obj = dx5Var.w;
        int i2 = dx5Var.y;
        if (i2 == 0) {
            d26.N(obj);
            String strReplace = ((kb0) this.c.e.q.getValue()).u.replace('-', '_');
            strReplace.getClass();
            k3b k3bVar = this.e;
            if (k3bVar != null) {
                if (!e77.i(k3bVar.q, strReplace)) {
                    k3bVar = null;
                }
                if (k3bVar != null) {
                    return k3bVar.t;
                }
            }
            this.b.getClass();
            dx5Var.v = strReplace;
            dx5Var.y = 1;
            Object objA = this.a.a("tSV0EBLAAZzb38nmM9zsSRahH9BTCDKQa67HpwTJEB92oFLOunJCkoLCsTO9Gwdv", strReplace, dx5Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
            str = strReplace;
            obj = objA;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = dx5Var.v;
            d26.N(obj);
        }
        af7 af7Var = (af7) obj;
        fe7 fe7Var = (fe7) af7Var.b;
        if (fe7Var != null) {
            if (!af7Var.a) {
                fe7Var = null;
            }
            if (fe7Var != null) {
                List<ie7> list = fe7Var.b;
                ArrayList arrayList = new ArrayList();
                for (ie7 ie7Var : list) {
                    String str4 = ie7Var.a;
                    if (str4 == null) {
                        qw5Var = null;
                    } else {
                        if (xcg.X0(str4)) {
                            str4 = null;
                        }
                        if (str4 == null || (str2 = ie7Var.b) == null) {
                            qw5Var = null;
                        } else {
                            if (xcg.X0(str2)) {
                                str2 = null;
                            }
                            if (str2 == null || (str3 = ie7Var.c) == null) {
                                qw5Var = null;
                            } else {
                                if (xcg.X0(str3)) {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    qw5Var = new qw5(str4, str2, str3);
                                } else {
                                    qw5Var = null;
                                }
                            }
                        }
                    }
                    if (qw5Var != null) {
                        arrayList.add(qw5Var);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    if (hashSet.add(((qw5) obj2).b)) {
                        arrayList2.add(obj2);
                    }
                }
                this.e = new k3b(str, arrayList2);
                return arrayList2;
            }
        }
        String str5 = af7Var.c;
        if (str5 == null) {
            str5 = "KLIPY request failed";
        }
        w46.h(str5);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
    
        if (r13 == r0) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(int r12, defpackage.la3 r13, java.lang.String r14) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.ex5
            if (r0 == 0) goto L14
            r0 = r13
            ex5 r0 = (defpackage.ex5) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.x = r1
        L12:
            r10 = r0
            goto L1a
        L14:
            ex5 r0 = new ex5
            r0.<init>(r11, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r10.v
            int r0 = r10.x
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L35
            if (r0 == r3) goto L31
            if (r0 != r2) goto L2b
            defpackage.d26.N(r13)
            goto L83
        L2b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r1
        L31:
            defpackage.d26.N(r13)
            return r13
        L35:
            defpackage.d26.N(r13)
            java.lang.CharSequence r13 = defpackage.xcg.y1(r14)
            java.lang.String r13 = r13.toString()
            int r14 = r13.length()
            jc3 r0 = defpackage.jc3.q
            if (r14 != 0) goto L51
            r10.x = r3
            java.lang.Object r11 = r11.c(r12, r10)
            if (r11 == r0) goto L82
            return r11
        L51:
            i9a r14 = r11.b
            r14.getClass()
            java.lang.String r14 = defpackage.jz1.x()
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r14 = r14.toLowerCase(r3)
            r14.getClass()
            int r3 = r14.length()
            if (r3 != 0) goto L6b
            r7 = r1
            goto L6c
        L6b:
            r7 = r14
        L6c:
            r10.x = r2
            java.lang.String r8 = "medium"
            java.lang.String r9 = "gif"
            hf7 r1 = r11.a
            java.lang.String r2 = "tSV0EBLAAZzb38nmM9zsSRahH9BTCDKQa67HpwTJEB92oFLOunJCkoLCsTO9Gwdv"
            r5 = 24
            java.lang.String r6 = r11.d
            r4 = r12
            r3 = r13
            java.lang.Object r13 = r1.b(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r13 != r0) goto L83
        L82:
            return r0
        L83:
            af7 r13 = (defpackage.af7) r13
            vw5 r11 = defpackage.dr4.Y(r13)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx5.b(int, la3, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(int i, la3 la3Var) {
        fx5 fx5Var;
        if (la3Var instanceof fx5) {
            fx5Var = (fx5) la3Var;
            int i2 = fx5Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fx5Var.x = i2 - Integer.MIN_VALUE;
            } else {
                fx5Var = new fx5(this, la3Var);
            }
        } else {
            fx5Var = new fx5(this, la3Var);
        }
        fx5 fx5Var2 = fx5Var;
        Object objC = fx5Var2.v;
        int i3 = fx5Var2.x;
        if (i3 == 0) {
            d26.N(objC);
            this.b.getClass();
            String lowerCase = jz1.x().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String str = lowerCase.length() == 0 ? null : lowerCase;
            fx5Var2.x = 1;
            objC = this.a.c("tSV0EBLAAZzb38nmM9zsSRahH9BTCDKQa67HpwTJEB92oFLOunJCkoLCsTO9Gwdv", i, 24, this.d, str, "medium", "gif", fx5Var2);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objC);
        }
        return dr4.Y((af7) objC);
    }
}
