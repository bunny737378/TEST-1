package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class iva implements wa9 {
    public final gt5 a;
    public final boolean b;
    public final z1h c;
    public final w1h d;
    public final w1h e;
    public final w1h f;
    public final s1b g;
    public final float h;

    public iva(gt5 gt5Var, boolean z, z1h z1hVar, w1h w1hVar, w1h w1hVar2, w1h w1hVar3, s1b s1bVar, float f) {
        this.a = gt5Var;
        this.b = z;
        this.c = z1hVar;
        this.d = w1hVar;
        this.e = w1hVar2;
        this.f = w1hVar3;
        this.g = s1bVar;
        this.h = f;
    }

    public static final int j(int i, iva ivaVar, int i2, int i3, lib libVar, lib libVar2) {
        if (ivaVar.b) {
            i3 = Math.round(((i2 - libVar2.t) / 2.0f) * 1.0f);
        }
        return Math.max(i + i3, (libVar != null ? libVar.t : 0) / 2);
    }

    @Override // defpackage.wa9
    public final int a(w67 w67Var, List list, int i) {
        return i(w67Var, list, i, new dp7((byte) 21));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v4 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // defpackage.wa9
    public final defpackage.xa9 b(defpackage.ab9 r45, java.util.List r46, long r47) {
        /*
            Method dump skipped, instruction units count: 1090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iva.b(ab9, java.util.List, long):xa9");
    }

    @Override // defpackage.wa9
    public final int c(w67 w67Var, List list, int i) {
        return i(w67Var, list, i, new dp7((byte) 20));
    }

    @Override // defpackage.wa9
    public final int d(w67 w67Var, List list, int i) {
        return h(w67Var, list, i, new dp7((byte) 23));
    }

    @Override // defpackage.wa9
    public final int e(w67 w67Var, List list, int i) {
        return h(w67Var, list, i, new dp7((byte) 22));
    }

    public final int f(w04 w04Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        int iL0 = pv2.l0(new int[]{i7, i3, i4, tl8.x(f, i6, 0)}, i5);
        s1b s1bVar = this.g;
        float fY0 = w04Var.y0(s1bVar.b);
        return h63.f(Math.max(i, Math.max(i2, ul8.R(tl8.w(fY0, Math.max(fY0, i6 / 2.0f), f) + iL0 + w04Var.y0(s1bVar.d)))) + i8, j);
    }

    public final int g(w04 w04Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, float f) {
        int i8 = i3 + i4;
        int iMax = Math.max(i5 + i8, Math.max(i7 + i8, tl8.x(f, i6, 0))) + i + i2;
        s1b s1bVar = this.g;
        eh7 eh7Var = eh7.q;
        return h63.g(Math.max(iMax, ul8.R((i6 + w04Var.y0(s1bVar.c(eh7Var) + s1bVar.b(eh7Var))) * f)), j);
    }

    public final int h(w67 w67Var, List list, int i, ut5 ut5Var) {
        Object obj;
        int iH0;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int iIntValue4;
        Object obj6;
        Object obj7;
        iva ivaVar = this;
        float fB = ivaVar.d.b();
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (e77.i(wj7.B((sa9) obj), "Leading")) {
                break;
            }
            i2++;
        }
        sa9 sa9Var = (sa9) obj;
        if (sa9Var != null) {
            iH0 = wj7.h0(i, sa9Var.D(Integer.MAX_VALUE));
            iIntValue = ((Number) ut5Var.p(sa9Var, Integer.valueOf(i))).intValue();
        } else {
            iH0 = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (e77.i(wj7.B((sa9) obj2), "Trailing")) {
                break;
            }
            i3++;
        }
        sa9 sa9Var2 = (sa9) obj2;
        if (sa9Var2 != null) {
            iH0 = wj7.h0(iH0, sa9Var2.D(Integer.MAX_VALUE));
            iIntValue2 = ((Number) ut5Var.p(sa9Var2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i4);
            if (e77.i(wj7.B((sa9) obj3), "Label")) {
                break;
            }
            i4++;
        }
        Object obj8 = (sa9) obj3;
        int iIntValue5 = obj8 != null ? ((Number) ut5Var.p(obj8, Integer.valueOf(tl8.x(fB, iH0, i)))).intValue() : 0;
        int size4 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i5);
            if (e77.i(wj7.B((sa9) obj4), "Prefix")) {
                break;
            }
            i5++;
        }
        sa9 sa9Var3 = (sa9) obj4;
        if (sa9Var3 != null) {
            iIntValue3 = ((Number) ut5Var.p(sa9Var3, Integer.valueOf(iH0))).intValue();
            iH0 = wj7.h0(iH0, sa9Var3.D(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i6);
            if (e77.i(wj7.B((sa9) obj5), "Suffix")) {
                break;
            }
            i6++;
        }
        sa9 sa9Var4 = (sa9) obj5;
        if (sa9Var4 != null) {
            iIntValue4 = ((Number) ut5Var.p(sa9Var4, Integer.valueOf(iH0))).intValue();
            iH0 = wj7.h0(iH0, sa9Var4.D(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj9 = list.get(i7);
            if (e77.i(wj7.B((sa9) obj9), "TextField")) {
                int iIntValue6 = ((Number) ut5Var.p(obj9, Integer.valueOf(iH0))).intValue();
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i8);
                    if (e77.i(wj7.B((sa9) obj6), "Hint")) {
                        break;
                    }
                    i8++;
                }
                Object obj10 = (sa9) obj6;
                int iIntValue7 = obj10 != null ? ((Number) ut5Var.p(obj10, Integer.valueOf(iH0))).intValue() : 0;
                int size8 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i9);
                    if (e77.i(wj7.B((sa9) obj7), "Supporting")) {
                        break;
                    }
                    i9++;
                }
                Object obj11 = (sa9) obj7;
                return ivaVar.f(w67Var, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue6, iIntValue5, iIntValue7, obj11 != null ? ((Number) ut5Var.p(obj11, Integer.valueOf(i))).intValue() : 0, h63.b(0, 0, 0, 0, 15), fB);
            }
            i7++;
            iIntValue4 = iIntValue4;
            ivaVar = this;
            iIntValue3 = iIntValue3;
        }
        throw b3.f("Collection contains no element matching the predicate.");
    }

    public final int i(w67 w67Var, List list, int i, ut5 ut5Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (e77.i(wj7.B((sa9) obj7), "TextField")) {
                int iIntValue = ((Number) ut5Var.p(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (e77.i(wj7.B((sa9) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                sa9 sa9Var = (sa9) obj2;
                int iIntValue2 = sa9Var != null ? ((Number) ut5Var.p(sa9Var, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (e77.i(wj7.B((sa9) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                sa9 sa9Var2 = (sa9) obj3;
                int iIntValue3 = sa9Var2 != null ? ((Number) ut5Var.p(sa9Var2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (e77.i(wj7.B((sa9) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                sa9 sa9Var3 = (sa9) obj4;
                int iIntValue4 = sa9Var3 != null ? ((Number) ut5Var.p(sa9Var3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (e77.i(wj7.B((sa9) obj5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                sa9 sa9Var4 = (sa9) obj5;
                int iIntValue5 = sa9Var4 != null ? ((Number) ut5Var.p(sa9Var4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (e77.i(wj7.B((sa9) obj6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                sa9 sa9Var5 = (sa9) obj6;
                int iIntValue6 = sa9Var5 != null ? ((Number) ut5Var.p(sa9Var5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    Object obj8 = list.get(i8);
                    if (e77.i(wj7.B((sa9) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                sa9 sa9Var6 = (sa9) obj;
                return g(w67Var, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, sa9Var6 != null ? ((Number) ut5Var.p(sa9Var6, Integer.valueOf(i))).intValue() : 0, h63.b(0, 0, 0, 0, 15), this.d.b());
            }
        }
        throw b3.f("Collection contains no element matching the predicate.");
    }
}
