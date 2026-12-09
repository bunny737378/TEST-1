package defpackage;

import android.graphics.Rect;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qak {
    public static final c27[] b;
    public static final a3a c;
    public static final a3a d;
    public static final a3a e;
    public final sak a;

    static {
        c27[] c27VarArr = new c27[4];
        for (int i = 0; i < 4; i++) {
            c27VarArr[i] = new c27((String) null);
        }
        b = c27VarArr;
        a3a a3aVar = new a3a(8);
        a3aVar.j(1, new c27("status bars source"));
        a3aVar.j(2, new c27("navigation bars source"));
        a3aVar.j(4, new c27("caption bar source"));
        a3aVar.j(8, new c27("IME source"));
        a3aVar.j(16, new c27("system gestures source"));
        a3aVar.j(32, new c27("mandatory system gestures source"));
        a3aVar.j(64, new c27("tappable element source"));
        a3aVar.j(128, new c27("display cutout source"));
        c = a3aVar;
        a3a a3aVar2 = new a3a(8);
        a3aVar2.j(1, new c27("status bars target"));
        a3aVar2.j(2, new c27("navigation bars target"));
        a3aVar2.j(4, new c27("caption bar target"));
        a3aVar2.j(8, new c27("IME target"));
        a3aVar2.j(16, new c27("system gestures target"));
        a3aVar2.j(32, new c27("mandatory system gestures target"));
        a3aVar2.j(64, new c27("tappable element target"));
        a3aVar2.j(128, new c27("display cutout target"));
        d = a3aVar2;
        a3a a3aVar3 = new a3a(8);
        oak.a.getClass();
        a3aVar3.j(1, nak.g);
        a3aVar3.j(2, nak.f);
        a3aVar3.j(4, nak.b);
        a3aVar3.j(8, nak.d);
        a3aVar3.j(16, nak.h);
        a3aVar3.j(32, nak.e);
        a3aVar3.j(64, nak.i);
        a3aVar3.j(128, nak.c);
        e = a3aVar3;
    }

    public qak(sak sakVar) {
        this.a = sakVar;
        q47.a();
    }

    public static boolean a(bl6 bl6Var, c27 c27Var) {
        return bl6Var == c27Var.b() || bl6Var == c27Var.d() || bl6Var == c27Var.c() || bl6Var == c27Var.a();
    }

    public static void d(lg8 lg8Var, c27 c27Var, u27 u27Var) {
        long jA = lg8Var.a().a();
        lg8Var.c(c27Var.b(), u27Var.a);
        lg8Var.c(c27Var.d(), u27Var.b);
        lg8Var.c(c27Var.c(), ((int) (jA >> 32)) - u27Var.c);
        lg8Var.c(c27Var.a(), ((int) (jA & 4294967295L)) - u27Var.d);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0091 A[DONT_INVERT, PHI: r8
      0x0091: PHI (r8v6 boolean) = (r8v5 boolean), (r8v7 boolean) binds: [B:9:0x002c, B:33:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0093 A[LOOP:0: B:8:0x001e->B:35:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0098 A[EDGE_INSN: B:53:0x0098->B:37:0x0098 BREAK  A[LOOP:0: B:8:0x001e->B:35:0x0093], SYNTHETIC] */
    public final boolean b(bl6 bl6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        c27 c27Var;
        c27 c27Var2;
        int i = 0;
        if (this.a.g() == null) {
            return false;
        }
        a3a a3aVar = e;
        int[] iArr = a3aVar.b;
        Object[] objArr = a3aVar.c;
        long[] jArr = a3aVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            z = false;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                    i = 0;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = i; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            int i6 = iArr[i5];
                            oak oakVar = (oak) objArr[i5];
                            if (a(bl6Var, ((pak) oakVar).c) || a(bl6Var, ((pak) oakVar).d) || !(i6 == -1 || (c27Var = (c27) c.b(i6)) == null || (!a(bl6Var, c27Var) && ((c27Var2 = (c27) d.b(i6)) == null || !a(bl6Var, c27Var2))))) {
                                z3 = true;
                                z = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                return z;
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                    i = 0;
                }
            }
        } else {
            z = false;
        }
        oak.a.getClass();
        pak pakVar = nak.j;
        if (a(bl6Var, pakVar.c) || a(bl6Var, pakVar.d)) {
            z2 = true;
            z = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            for (c27 c27Var3 : b) {
                if (a(bl6Var, c27Var3)) {
                    return true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0188  */
    /* JADX WARN: Code duplicated, block: B:102:0x018e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0196  */
    /* JADX WARN: Code duplicated, block: B:107:0x019e  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:123:0x0201 A[LOOP:2: B:108:0x01a3->B:123:0x0201, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0127 A[PHI: r1 r13
      0x0127: PHI (r1v31 bd4) = (r1v29 bd4), (r1v42 bd4), (r1v53 bd4) binds: [B:34:0x00a7, B:55:0x00e9, B:72:0x0125] A[DONT_GENERATE, DONT_INLINE]
      0x0127: PHI (r13v12 c27) = (r13v9 c27), (r13v16 c27), (r13v19 c27) binds: [B:34:0x00a7, B:55:0x00e9, B:72:0x0125] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0155 A[LOOP:0: B:5:0x0018->B:88:0x0155, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0168  */
    /* JADX WARN: Code duplicated, block: B:93:0x0170  */
    /* JADX WARN: Code duplicated, block: B:95:0x0178 A[PHI: r1 r2
      0x0178: PHI (r1v16 c27) = (r1v15 c27), (r1v20 c27) binds: [B:94:0x0176, B:18:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x0178: PHI (r2v15 bd4) = (r2v14 bd4), (r2v23 bd4) binds: [B:94:0x0176, B:18:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    public final void c(lg8 lg8Var, bl6 bl6Var) {
        pak pakVar;
        c27 c27Var;
        c27[] c27VarArr;
        int length;
        int i;
        int i2;
        c27 c27Var2;
        int i3;
        hak hakVarG;
        bd4 bd4VarH;
        hak hakVarG2;
        bd4 bd4VarH2;
        c27 c27Var3;
        hak hakVarG3;
        bd4 bd4VarH3;
        int i4;
        u27 u27Var;
        hak hakVarG4;
        bd4 bd4VarH4;
        a3a a3aVar = e;
        int[] iArr = a3aVar.b;
        Object[] objArr = a3aVar.c;
        long[] jArr = a3aVar.a;
        int length2 = jArr.length - 2;
        u27 u27VarA = u27.e;
        sak sakVar = this.a;
        if (length2 >= 0) {
            int i5 = 0;
            while (true) {
                long j = jArr[i5];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8;
                    int i7 = 8 - ((~(i5 - length2)) >>> 31);
                    int i8 = 0;
                    while (true) {
                        if (i8 < i7) {
                            if ((255 & j) < 128) {
                                int i9 = (i5 << 3) + i8;
                                int i10 = iArr[i9];
                                oak oakVar = (oak) objArr[i9];
                                i4 = i6;
                                u27 u27VarJ = null;
                                if (!a(bl6Var, ((pak) oakVar).c)) {
                                    c27 c27Var4 = ((pak) oakVar).d;
                                    if (a(bl6Var, c27Var4)) {
                                        oak.a.getClass();
                                        if (oakVar != nak.j) {
                                            if (oakVar != nak.d && (hakVarG4 = sakVar.g()) != null) {
                                                u27VarJ = hakVarG4.a.j(i10);
                                            }
                                            u27Var = u27VarJ;
                                            if (u27Var == null) {
                                                return;
                                            }
                                            d(lg8Var, c27Var4, u27Var);
                                            return;
                                        }
                                        hak hakVarG5 = sakVar.g();
                                        if (hakVarG5 == null) {
                                            return;
                                        }
                                        bd4VarH4 = hakVarG5.a.h();
                                        if (bd4VarH4 != null) {
                                            u27VarA = bd4VarH4.a();
                                        }
                                    } else if (i10 != -1 && (c27Var4 = (c27) c.b(i10)) != null) {
                                        if (a(bl6Var, c27Var4)) {
                                            oak.a.getClass();
                                            if (oakVar != nak.j) {
                                                rak rakVar = (rak) sakVar.i(i10).getValue();
                                                u27Var = rakVar != null ? rakVar.a : null;
                                                if (u27Var == null) {
                                                    return;
                                                }
                                                d(lg8Var, c27Var4, u27Var);
                                                return;
                                            }
                                            hak hakVarG6 = sakVar.g();
                                            if (hakVarG6 == null) {
                                                return;
                                            }
                                            bd4VarH4 = hakVarG6.a.h();
                                            if (bd4VarH4 != null) {
                                                u27VarA = bd4VarH4.a();
                                            }
                                        } else {
                                            c27Var4 = (c27) d.b(i10);
                                            if (c27Var4 != null && a(bl6Var, c27Var4)) {
                                                oak.a.getClass();
                                                if (oakVar != nak.j) {
                                                    rak rakVar2 = (rak) sakVar.i(i10).getValue();
                                                    u27Var = rakVar2 != null ? rakVar2.b : null;
                                                    if (u27Var == null) {
                                                        return;
                                                    }
                                                    d(lg8Var, c27Var4, u27Var);
                                                    return;
                                                }
                                                hak hakVarG7 = sakVar.g();
                                                if (hakVarG7 == null) {
                                                    return;
                                                }
                                                bd4VarH4 = hakVarG7.a.h();
                                                if (bd4VarH4 != null) {
                                                    u27VarA = bd4VarH4.a();
                                                }
                                            }
                                        }
                                    }
                                    d(lg8Var, c27Var4, u27VarA);
                                    return;
                                }
                                c27Var3 = ((pak) oakVar).c;
                                oak.a.getClass();
                                if (oakVar != nak.j) {
                                    hak hakVarG8 = sakVar.g();
                                    u27 u27VarI = hakVarG8 != null ? hakVarG8.a.i(i10) : null;
                                    if (u27VarI != null) {
                                        d(lg8Var, c27Var3, u27VarI);
                                        return;
                                    }
                                    return;
                                }
                                hak hakVarG9 = sakVar.g();
                                if (hakVarG9 == null) {
                                    return;
                                }
                                bd4VarH3 = hakVarG9.a.h();
                                if (bd4VarH3 != null) {
                                    u27VarA = bd4VarH3.a();
                                }
                            } else {
                                i4 = i6;
                            }
                            j >>= i4;
                            i8++;
                            i6 = i4;
                        } else {
                            if (i7 == i6) {
                                if (i5 != length2) {
                                    i5++;
                                }
                            }
                            oak.a.getClass();
                            pakVar = nak.j;
                            if (!a(bl6Var, pakVar.c)) {
                                c27Var = pakVar.d;
                                if (a(bl6Var, c27Var)) {
                                    hakVarG2 = sakVar.g();
                                    if (hakVarG2 != null) {
                                        bd4VarH2 = hakVarG2.a.h();
                                        if (bd4VarH2 != null) {
                                            u27VarA = bd4VarH2.a();
                                        }
                                        d(lg8Var, c27Var, u27VarA);
                                        return;
                                    }
                                    return;
                                }
                                c27VarArr = b;
                                length = c27VarArr.length;
                                i = 0;
                                i2 = 0;
                                while (i2 < length) {
                                    c27Var2 = c27VarArr[i2];
                                    i3 = i + 1;
                                    if (a(bl6Var, c27Var2)) {
                                        hakVarG = sakVar.g();
                                        if (hakVarG != null || (bd4VarH = hakVarG.a.h()) == null) {
                                            return;
                                        }
                                        List listE = Build.VERSION.SDK_INT >= 28 ? n50.e(bd4VarH.a) : Collections.EMPTY_LIST;
                                        if (i < listE.size()) {
                                            Rect rect = (Rect) listE.get(i);
                                            lg8Var.c(c27Var2.b(), rect.left);
                                            lg8Var.c(c27Var2.d(), rect.top);
                                            lg8Var.c(c27Var2.c(), rect.right);
                                            lg8Var.c(c27Var2.a(), rect.bottom);
                                            return;
                                        }
                                        return;
                                    }
                                    i2++;
                                    i = i3;
                                }
                                return;
                            }
                            c27Var3 = pakVar.c;
                            hakVarG3 = sakVar.g();
                            if (hakVarG3 == null) {
                                return;
                            }
                            bd4VarH3 = hakVarG3.a.h();
                            if (bd4VarH3 != null) {
                                u27VarA = bd4VarH3.a();
                            }
                        }
                    }
                } else if (i5 != length2) {
                    i5++;
                } else {
                    oak.a.getClass();
                    pakVar = nak.j;
                    if (!a(bl6Var, pakVar.c)) {
                        c27Var = pakVar.d;
                        if (a(bl6Var, c27Var)) {
                            hakVarG2 = sakVar.g();
                            if (hakVarG2 != null) {
                                bd4VarH2 = hakVarG2.a.h();
                                if (bd4VarH2 != null) {
                                    u27VarA = bd4VarH2.a();
                                }
                                d(lg8Var, c27Var, u27VarA);
                                return;
                            }
                            return;
                        }
                        c27VarArr = b;
                        length = c27VarArr.length;
                        i = 0;
                        i2 = 0;
                        while (i2 < length) {
                            c27Var2 = c27VarArr[i2];
                            i3 = i + 1;
                            if (a(bl6Var, c27Var2)) {
                                hakVarG = sakVar.g();
                                if (hakVarG != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            i2++;
                            i = i3;
                        }
                        return;
                    }
                    c27Var3 = pakVar.c;
                    hakVarG3 = sakVar.g();
                    if (hakVarG3 == null) {
                        return;
                    }
                    bd4VarH3 = hakVarG3.a.h();
                    if (bd4VarH3 != null) {
                        u27VarA = bd4VarH3.a();
                    }
                }
            }
        } else {
            oak.a.getClass();
            pakVar = nak.j;
            if (!a(bl6Var, pakVar.c)) {
                c27Var = pakVar.d;
                if (a(bl6Var, c27Var)) {
                    hakVarG2 = sakVar.g();
                    if (hakVarG2 != null) {
                        bd4VarH2 = hakVarG2.a.h();
                        if (bd4VarH2 != null) {
                            u27VarA = bd4VarH2.a();
                        }
                        d(lg8Var, c27Var, u27VarA);
                        return;
                    }
                    return;
                }
                c27VarArr = b;
                length = c27VarArr.length;
                i = 0;
                i2 = 0;
                while (i2 < length) {
                    c27Var2 = c27VarArr[i2];
                    i3 = i + 1;
                    if (a(bl6Var, c27Var2)) {
                        hakVarG = sakVar.g();
                        if (hakVarG != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    i2++;
                    i = i3;
                }
                return;
            }
            c27Var3 = pakVar.c;
            hakVarG3 = sakVar.g();
            if (hakVarG3 == null) {
                return;
            }
            bd4VarH3 = hakVarG3.a.h();
            if (bd4VarH3 != null) {
                u27VarA = bd4VarH3.a();
            }
        }
        d(lg8Var, c27Var3, u27VarA);
    }
}
