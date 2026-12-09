package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ek0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ ek0(ArrayList arrayList, long j, om7 om7Var) {
        this.q = (byte) 2;
        this.u = arrayList;
        this.t = j;
        this.v = om7Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        j56 j56Var;
        byte b = this.q;
        long j = this.t;
        woi woiVar = woi.a;
        Object obj2 = this.v;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                lib libVar = (lib) obj3;
                kib kibVar = (kib) obj;
                kibVar.getClass();
                int iN0 = kibVar.N0(8.0f);
                kibVar.g(libVar, zsk.u(ul8.R(Float.intBitsToFloat((int) (j >> 32)) - (libVar.q / 2.0f)), iN0, Math.max(iN0, (g63.h(((g63) obj2).a) - libVar.q) - iN0)), Math.max(iN0 / 2, ul8.R((Float.intBitsToFloat((int) (j & 4294967295L)) - libVar.t) - iN0)), 0.0f);
                break;
            case 1:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                if (((Number) ((d5g) obj3).getValue()).floatValue() - ((b4b) obj2).h() > 1.0f) {
                    ph4.H0(ph4Var, wl2.c(0.96f, j), 0L, 0L, 0.0f, null, 0, 126);
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj3;
                om7 om7Var = (om7) obj2;
                kib kibVar2 = (kib) obj;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    ap7 ap7Var = (ap7) arrayList.get(i);
                    boolean zU0 = om7Var.t.u0();
                    boolean z = ap7Var.d;
                    if (ap7Var.r == Integer.MIN_VALUE) {
                        m17.a("position() should be called first");
                    }
                    List list = ap7Var.c;
                    int size2 = list.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        lib libVar2 = (lib) list.get(i2);
                        int i3 = size;
                        int i4 = ap7Var.s - (z ? libVar2.t : libVar2.q);
                        int i5 = ap7Var.t;
                        woi woiVar2 = woiVar;
                        om7 om7Var2 = om7Var;
                        long j2 = ap7Var.w;
                        int i6 = i;
                        boolean z2 = zU0;
                        fm7 fm7VarA = ap7Var.j.a(i2, ap7Var.b);
                        if (fm7VarA != null) {
                            if (z2) {
                                fm7VarA.n = j2;
                            } else {
                                long jD = r47.d(!r47.b(fm7VarA.n, 9223372034707292159L) ? fm7VarA.n : j2, ((r47) fm7VarA.r.getValue()).a);
                                if ((ap7Var.l(j2) <= i4 && ap7Var.l(jD) <= i4) || (ap7Var.l(j2) >= i5 && ap7Var.l(jD) >= i5)) {
                                    fm7VarA.b();
                                }
                                j2 = jD;
                            }
                            j56Var = fm7VarA.o;
                        } else {
                            arrayList = arrayList;
                            z = z;
                            list = list;
                            size2 = size2;
                            j56Var = null;
                        }
                        long jD2 = r47.d(j2, j);
                        if (!z2 && fm7VarA != null) {
                            fm7VarA.m = jD2;
                        }
                        if (j56Var != null) {
                            kib.r(kibVar2, libVar2, jD2, j56Var);
                        } else {
                            kib.p(kibVar2, libVar2, jD2);
                        }
                        i2++;
                        size = i3;
                        arrayList = arrayList;
                        woiVar = woiVar2;
                        om7Var = om7Var2;
                        i = i6;
                        zU0 = z2;
                        z = z;
                        list = list;
                        size2 = size2;
                    }
                    i++;
                }
                break;
            case 3:
                zz zzVar = (zz) obj3;
                zz zzVar2 = (zz) obj2;
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                ei7Var.a();
                if (cf4.b(((cf4) zzVar.getValue()).q, 0.0f) > 0) {
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(ei7Var.y0(((cf4) zzVar2.getValue()).q))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ei7Var.q.i() & 4294967295L)) - ei7Var.y0(3.0f))) & 4294967295L);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(ei7Var.y0(((cf4) zzVar.getValue()).q))) << 32) | (((long) Float.floatToRawIntBits(ei7Var.y0(3.0f))) & 4294967295L);
                    float fY0 = ei7Var.y0(1.5f);
                    ph4.H(ei7Var, this.t, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fY0)) << 32) | (((long) Float.floatToRawIntBits(fY0)) & 4294967295L), null, 0.0f, 240);
                }
                break;
            default:
                t8g t8gVar = (t8g) obj2;
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                o7g.Z(ph4Var2, (lu3) obj3, 0L, ysf.b(ph4Var2.i()), t8gVar.h, t8gVar.g, this.t, t8gVar.c, 1.0f);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ek0(Object obj, Object obj2, long j, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = j;
    }

    public /* synthetic */ ek0(long j, Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = j;
        this.u = obj;
        this.v = obj2;
    }
}
