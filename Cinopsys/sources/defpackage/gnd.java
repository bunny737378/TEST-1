package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gnd implements ut5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ gnd(byte b) {
        this.q = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        h40 h40Var;
        Object objA;
        switch (this.q) {
            case 0:
                return Integer.valueOf(((io5) obj2).a);
            case 1:
                ov7 ov7Var = (ov7) obj2;
                return bn1.h(ov7Var.c(), knd.a(ov7Var.b(), knd.j, (bkd) obj));
            case 2:
                e6h e6hVar = (e6h) obj2;
                return e6hVar != null ? e6h.a(e6hVar.a, qt.M(Float.NaN, 0L)) : false ? Boolean.FALSE : bn1.h(Float.valueOf(e6h.c(e6hVar.a)), knd.a(new f6h(e6h.b(e6hVar.a)), knd.x, (bkd) obj));
            case 3:
                long j = ((f6h) obj2).a;
                if (f6h.a(j, 8589934592L)) {
                    return 0;
                }
                if (f6h.a(j, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
            case 4:
                a40 a40Var = (a40) obj2;
                Object obj3 = a40Var.a;
                obj3.getClass();
                return bn1.h(knd.a((x30) obj3, knd.c, (bkd) obj), Integer.valueOf(a40Var.b), Integer.valueOf(a40Var.c), a40Var.d);
            case 5:
                rma rmaVar = (rma) obj2;
                return rmaVar != null ? rma.c(rmaVar.a, 9205357640488583168L) : false ? Boolean.FALSE : bn1.h(Float.valueOf(Float.intBitsToFloat((int) (rmaVar.a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (rmaVar.a & 4294967295L))));
            case 6:
                bkd bkdVar = (bkd) obj;
                List list = ((pd8) obj2).q;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(knd.a((kd8) list.get(i), knd.A, bkdVar));
                }
                return arrayList;
            case 7:
                return ((kd8) obj2).a.toLanguageTag();
            case 8:
                bkd bkdVar2 = (bkd) obj;
                yu7 yu7Var = (yu7) obj2;
                return bn1.h(knd.a(new vu7(yu7Var.a), knd.C, bkdVar2), knd.a(new xu7(yu7Var.b), knd.D, bkdVar2), knd.a(new wu7(yu7Var.c), knd.E, bkdVar2));
            case 9:
                return Float.valueOf(((vu7) obj2).a);
            case 10:
                return Integer.valueOf(((xu7) obj2).a);
            case 11:
                return Integer.valueOf(((wu7) obj2).a);
            case 12:
                nv7 nv7Var = (nv7) obj2;
                return bn1.h(nv7Var.c(), knd.a(nv7Var.b(), knd.j, (bkd) obj));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bkd bkdVar3 = (bkd) obj;
                x30 x30Var = (x30) obj2;
                if (x30Var instanceof t3b) {
                    h40Var = h40.q;
                } else if (x30Var instanceof f2g) {
                    h40Var = h40.t;
                } else if (x30Var instanceof wxi) {
                    h40Var = h40.u;
                } else if (x30Var instanceof qsi) {
                    h40Var = h40.v;
                } else if (x30Var instanceof ov7) {
                    h40Var = h40.w;
                } else if (x30Var instanceof nv7) {
                    h40Var = h40.x;
                } else {
                    if (!(x30Var instanceof jcg)) {
                        vbd.i();
                        return null;
                    }
                    h40Var = h40.y;
                }
                switch (h40Var.ordinal()) {
                    case 0:
                        x30Var.getClass();
                        objA = knd.a((t3b) x30Var, knd.h, bkdVar3);
                        break;
                    case 1:
                        x30Var.getClass();
                        objA = knd.a((f2g) x30Var, knd.i, bkdVar3);
                        break;
                    case 2:
                        x30Var.getClass();
                        objA = knd.a((wxi) x30Var, knd.d, bkdVar3);
                        break;
                    case 3:
                        x30Var.getClass();
                        objA = knd.a((qsi) x30Var, knd.e, bkdVar3);
                        break;
                    case 4:
                        x30Var.getClass();
                        objA = knd.a((ov7) x30Var, knd.f, bkdVar3);
                        break;
                    case 5:
                        x30Var.getClass();
                        objA = knd.a((nv7) x30Var, knd.g, bkdVar3);
                        break;
                    case 6:
                        x30Var.getClass();
                        objA = ((jcg) x30Var).b();
                        break;
                    default:
                        qp3.c();
                        return null;
                }
                return bn1.h(h40Var, objA);
            case 14:
                return ((wxi) obj2).a();
            case 15:
                bkd bkdVar4 = (bkd) obj;
                t3b t3bVar = (t3b) obj2;
                Object objA2 = knd.a(new xyg(t3bVar.b), knd.r, bkdVar4);
                Object objA3 = knd.a(new n0h(t3bVar.c), knd.s, bkdVar4);
                Object objA4 = knd.a(new e6h(t3bVar.d), knd.w, bkdVar4);
                h4h h4hVar = t3bVar.e;
                h4h h4hVar2 = h4h.c;
                Object objA5 = knd.a(h4hVar, knd.m, bkdVar4);
                Object objA6 = knd.a(t3bVar.f, dok.J0, bkdVar4);
                yu7 yu7Var2 = t3bVar.g;
                yu7 yu7Var3 = yu7.d;
                return bn1.h(objA2, objA3, objA4, objA5, objA6, knd.a(yu7Var2, knd.B, bkdVar4), knd.a(new ku7(t3bVar.h), dok.L0, bkdVar4), knd.a(new fr6(t3bVar.i), knd.t, bkdVar4), knd.a(t3bVar.j, dok.M0, bkdVar4));
            case 16:
                bkd bkdVar5 = (bkd) obj;
                f2g f2gVar = (f2g) obj2;
                wl2 wl2Var = new wl2(f2gVar.b.b());
                jnd jndVar = knd.q;
                Object objA7 = knd.a(wl2Var, jndVar, bkdVar5);
                e6h e6hVar2 = new e6h(f2gVar.c);
                jnd jndVar2 = knd.w;
                Object objA8 = knd.a(e6hVar2, jndVar2, bkdVar5);
                po5 po5Var = f2gVar.d;
                po5 po5Var2 = po5.t;
                Object objA9 = knd.a(po5Var, knd.n, bkdVar5);
                Object objA10 = knd.a(f2gVar.e, knd.u, bkdVar5);
                Object objA11 = knd.a(f2gVar.f, knd.v, bkdVar5);
                String str = f2gVar.h;
                Object objA12 = knd.a(new e6h(f2gVar.i), jndVar2, bkdVar5);
                Object objA13 = knd.a(f2gVar.j, knd.o, bkdVar5);
                Object objA14 = knd.a(f2gVar.k, knd.l, bkdVar5);
                pd8 pd8Var = f2gVar.l;
                pd8 pd8Var2 = pd8.u;
                return bn1.h(objA7, objA8, objA9, objA10, objA11, -1, str, objA12, objA13, objA14, knd.a(pd8Var, knd.z, bkdVar5), knd.a(new wl2(f2gVar.m), jndVar, bkdVar5), knd.a(f2gVar.n, knd.k, bkdVar5), knd.a(f2gVar.o, knd.p, bkdVar5));
            case 17:
                return Integer.valueOf(((lqd) obj2).a.h());
            case 18:
                Collection collection = (List) obj;
                List list2 = (List) obj2;
                if (collection == null) {
                    collection = mp4.q;
                }
                return ql2.f1(collection, list2);
            case 19:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayList2 = new ArrayList(list3);
                arrayList2.addAll(list4);
                return arrayList2;
            case 20:
                return (dc5) obj;
            case 21:
                Float f = (Float) obj;
                ((Float) obj2).getClass();
                return f;
            case 22:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 23:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 24:
                return (hgd) obj;
            case 25:
                return (String) obj;
            case 26:
                return (woi) obj;
            case 27:
                List list5 = (List) obj;
                List list6 = (List) obj2;
                if (list5 == null) {
                    return list6;
                }
                ArrayList arrayList3 = new ArrayList(list5);
                arrayList3.addAll(list6);
                return arrayList3;
            case 28:
                return (wm2) obj;
            default:
                return (fje) obj;
        }
    }
}
