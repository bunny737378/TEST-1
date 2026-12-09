package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ju0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ju0(i9a i9aVar, ulh ulhVar, ui uiVar) {
        this.q = (byte) 25;
        this.t = ulhVar;
        this.u = uiVar;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:147:0x040c  */
    /* JADX WARN: Code duplicated, block: B:149:0x041b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0469  */
    /* JADX WARN: Code duplicated, block: B:174:0x047a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0489  */
    /* JADX WARN: Code duplicated, block: B:197:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:200:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:202:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:206:0x0502  */
    /* JADX WARN: Code duplicated, block: B:208:0x050d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0521  */
    /* JADX WARN: Code duplicated, block: B:214:0x0529  */
    /* JADX WARN: Code duplicated, block: B:215:0x052b  */
    /* JADX WARN: Code duplicated, block: B:217:0x0533  */
    /* JADX WARN: Code duplicated, block: B:218:0x0535  */
    /* JADX WARN: Code duplicated, block: B:220:0x053b  */
    /* JADX WARN: Code duplicated, block: B:221:0x053d  */
    /* JADX WARN: Code duplicated, block: B:223:0x0545  */
    /* JADX WARN: Code duplicated, block: B:227:0x054d  */
    /* JADX WARN: Code duplicated, block: B:230:0x055e  */
    /* JADX WARN: Code duplicated, block: B:232:0x056d  */
    /* JADX WARN: Code duplicated, block: B:291:0x0688  */
    /* JADX WARN: Code duplicated, block: B:387:0x041e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x048c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x04f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x0549 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0570 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v63 */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Float fValueOf;
        Typeface typefaceA;
        ski skiVar;
        k3b k3bVar;
        Object objJ;
        Object objJ2;
        int size;
        int i;
        po5 po5Var;
        int size2;
        int i2;
        po5 po5Var2;
        po5 po5Var3;
        int size3;
        int i3;
        Object obj2;
        po5 po5Var4;
        int i4;
        Object obj3;
        int size4;
        int i5;
        Object obj4;
        ArrayList arrayList;
        int size5;
        int i6;
        Object obj5;
        cs7 cs7Var;
        byte b = 2;
        byte b2 = 3;
        byte b3 = 26;
        boolean z = false;
        ?? skiVar2 = 0;
        switch (this.q) {
            case 0:
                ku0 ku0Var = (ku0) this.t;
                lu0 lu0Var = (lu0) this.u;
                woi woiVar = woi.a;
                h8h h8hVar = ku0Var.G;
                if (h8hVar != null) {
                    h8hVar.b();
                }
                ku0Var.G = null;
                sv2 sv2Var = lu0Var.t;
                if (sv2Var != null) {
                    sv2Var.g0(woiVar);
                }
                lu0Var.t = null;
                return woiVar;
            case 1:
                xu0 xu0Var = (xu0) this.t;
                a03 a03Var = (a03) this.u;
                xu0Var.a(a03Var);
                return new cv0(xu0Var, a03Var, z ? (byte) 1 : (byte) 0);
            case 2:
                kib.s((kib) obj, (lib) this.t, 0, 0, ((dj1) this.u).G, 4);
                return woi.a;
            case 3:
                em1 em1Var = (em1) this.t;
                zz zzVar = (zz) this.u;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fW = tl8.w(1.0f, 0.86f, ((Number) zzVar.getValue()).floatValue());
                xcdVar.o(fW);
                xcdVar.p(fW);
                xcdVar.v(v7h.I(0.5f, 1.0f));
                xcdVar.D(((Number) zzVar.getValue()).floatValue() * xcdVar.K.b() * dm1.j);
                r5g r5gVar = (r5g) em1Var.b.listIterator();
                if (r5gVar.hasNext()) {
                    float fFloatValue = ((Number) ((et5) r5gVar.next()).b()).floatValue();
                    while (r5gVar.hasNext()) {
                        fFloatValue = Math.max(fFloatValue, ((Number) ((et5) r5gVar.next()).b()).floatValue());
                    }
                    fValueOf = Float.valueOf(fFloatValue);
                } else {
                    fValueOf = null;
                }
                xcdVar.c(1.0f - (fValueOf != null ? fValueOf.floatValue() : 0.0f));
                return woi.a;
            case 4:
                bch bchVar = (bch) this.t;
                ech echVar = (ech) this.u;
                ((kd4) obj).getClass();
                if (bchVar != null && echVar != null) {
                    bchVar.b(echVar, echVar);
                }
                return new cv0(bchVar, echVar, (byte) 1);
            case 5:
                e4a e4aVar = (e4a) this.t;
                fj3 fj3Var = (fj3) this.u;
                jg3 jg3Var = (jg3) obj;
                jg3Var.getClass();
                za8 za8Var = ((yj3) e4aVar.getValue()).j;
                if (za8Var != null) {
                    String str = za8Var.b;
                    fj3Var.getClass();
                    str.getClass();
                    i53.A(e9e.r(fj3Var), null, null, new xg3(fj3Var, str, jg3Var, null, (byte) 1), 3);
                }
                return woi.a;
            case 6:
                f14 f14Var = (f14) this.t;
                c14 c14Var = (c14) this.u;
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                f14Var.b.K(bjdVar, c14Var);
                return woi.a;
            case 7:
                kc4 kc4Var = (kc4) this.t;
                bc4 bc4Var = (bc4) this.u;
                ((IOException) obj).getClass();
                synchronized (kc4Var) {
                    bc4Var.e();
                }
                return woi.a;
            case 8:
                pe8 pe8Var = (pe8) this.t;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.u;
                Object obj6 = ((LinkedHashMap) pe8Var.q).get(r1d.a(obj.getClass()));
                rs4 rs4Var = obj6 instanceof rs4 ? (rs4) obj6 : null;
                ((LinkedHashMap) pe8Var.t).get(obj);
                Object obj7 = linkedHashMap.get(obj);
                if (obj7 == null) {
                    if (rs4Var == null || (obj7 = (Map) rs4Var.c.j(obj)) == null) {
                        obj7 = np4.q;
                    }
                    linkedHashMap.put(obj, obj7);
                }
                Map map = (Map) obj7;
                if (rs4Var != null) {
                    return new v5a(obj, rs4Var.b.j(obj), map, rs4Var.d);
                }
                ds.r(bjb.o("Unknown screen ", obj));
                return null;
            case 9:
                gt5 gt5Var = (gt5) this.t;
                gy0 gy0Var = (gy0) this.u;
                b9e b9eVar = (b9e) obj;
                b9eVar.getClass();
                gt5Var.j(new hgi(b9eVar, new pz4(gy0Var, (byte) 1)));
                return woi.a;
            case 10:
                hn5 hn5Var = (hn5) this.t;
                qki qkiVar = (qki) this.u;
                gt5 gt5Var2 = (gt5) obj;
                ln5 ln5Var = hn5Var.d;
                bv bvVar = hn5Var.a;
                d2 d2Var = hn5Var.f;
                gn5 gn5Var = qkiVar.a;
                if (gn5Var instanceof kn5) {
                    List list = ((kn5) gn5Var).x;
                    po5 po5Var5 = qkiVar.b;
                    int i7 = qkiVar.c;
                    ArrayList arrayList2 = new ArrayList(list.size());
                    int size6 = list.size();
                    for (int i8 = 0; i8 < size6; i8++) {
                        Object obj8 = list.get(i8);
                        if (e77.i(((ebd) obj8).b, po5Var5) && i7 == 0) {
                            arrayList2.add(obj8);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList(list.size());
                        int size7 = list.size();
                        for (int i9 = 0; i9 < size7; i9++) {
                            Object obj9 = list.get(i9);
                            ((ebd) obj9).getClass();
                            if (i7 == 0) {
                                arrayList3.add(obj9);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            list = arrayList3;
                        }
                        int iA = po5Var5.compareTo(po5.t);
                        int i10 = po5Var5.q;
                        if (iA < 0) {
                            int size8 = list.size();
                            po5 po5Var6 = null;
                            po5 po5Var7 = null;
                            for (int i11 = 0; i11 < size8; i11++) {
                                po5 po5Var8 = ((ebd) list.get(i11)).b;
                                int i12 = po5Var8.q;
                                if (e77.s(i12, i10) < 0) {
                                    if (po5Var6 == null || e77.s(i12, po5Var6.q) > 0) {
                                        po5Var6 = po5Var8;
                                    }
                                } else if (e77.s(i12, i10) <= 0) {
                                    po5Var6 = po5Var8;
                                    po5Var7 = po5Var6;
                                    if (po5Var6 == null) {
                                        po5Var6 = po5Var7;
                                    }
                                    arrayList = new ArrayList(list.size());
                                    size5 = list.size();
                                    for (i6 = 0; i6 < size5; i6++) {
                                        obj5 = list.get(i6);
                                        if (e77.i(((ebd) obj5).b, po5Var6)) {
                                            arrayList.add(obj5);
                                        }
                                    }
                                    arrayList2 = arrayList;
                                } else if (po5Var7 == null || e77.s(i12, po5Var7.q) < 0) {
                                    po5Var7 = po5Var8;
                                }
                            }
                            if (po5Var6 == null) {
                                po5Var6 = po5Var7;
                            }
                            arrayList = new ArrayList(list.size());
                            size5 = list.size();
                            while (i6 < size5) {
                                obj5 = list.get(i6);
                                if (e77.i(((ebd) obj5).b, po5Var6)) {
                                    arrayList.add(obj5);
                                }
                            }
                            arrayList2 = arrayList;
                        } else {
                            po5 po5Var9 = po5.u;
                            if (po5Var5.compareTo(po5Var9) > 0) {
                                int size9 = list.size();
                                po5 po5Var10 = null;
                                po5 po5Var11 = null;
                                for (int i13 = 0; i13 < size9; i13++) {
                                    po5 po5Var12 = ((ebd) list.get(i13)).b;
                                    int i14 = po5Var12.q;
                                    if (e77.s(i14, i10) < 0) {
                                        if (po5Var10 == null || e77.s(i14, po5Var10.q) > 0) {
                                            po5Var10 = po5Var12;
                                        }
                                    } else if (e77.s(i14, i10) <= 0) {
                                        po5Var10 = po5Var12;
                                        po5Var11 = po5Var10;
                                        if (po5Var11 != null) {
                                            po5Var10 = po5Var11;
                                        }
                                        arrayList2 = new ArrayList(list.size());
                                        size4 = list.size();
                                        for (i5 = 0; i5 < size4; i5++) {
                                            obj4 = list.get(i5);
                                            if (e77.i(((ebd) obj4).b, po5Var10)) {
                                                arrayList2.add(obj4);
                                            }
                                        }
                                    } else if (po5Var11 == null || e77.s(i14, po5Var11.q) < 0) {
                                        po5Var11 = po5Var12;
                                    }
                                }
                                if (po5Var11 != null) {
                                    po5Var10 = po5Var11;
                                }
                                arrayList2 = new ArrayList(list.size());
                                size4 = list.size();
                                while (i5 < size4) {
                                    obj4 = list.get(i5);
                                    if (e77.i(((ebd) obj4).b, po5Var10)) {
                                        arrayList2.add(obj4);
                                    }
                                }
                            } else {
                                int size10 = list.size();
                                po5 po5Var13 = null;
                                po5 po5Var14 = null;
                                for (int i15 = 0; i15 < size10; i15++) {
                                    po5 po5Var15 = ((ebd) list.get(i15)).b;
                                    if (e77.s(po5Var15.q, po5Var9.q) <= 0) {
                                        int i16 = po5Var15.q;
                                        if (e77.s(i16, i10) < 0) {
                                            if (po5Var13 == null || e77.s(i16, po5Var13.q) > 0) {
                                                po5Var13 = po5Var15;
                                            }
                                        } else if (e77.s(i16, i10) <= 0) {
                                            po5Var13 = po5Var15;
                                            po5Var14 = po5Var13;
                                            if (po5Var14 != null) {
                                                po5Var13 = po5Var14;
                                            }
                                            arrayList2 = new ArrayList(list.size());
                                            size = list.size();
                                            for (i = 0; i < size; i++) {
                                                obj3 = list.get(i);
                                                if (e77.i(((ebd) obj3).b, po5Var13)) {
                                                    arrayList2.add(obj3);
                                                }
                                            }
                                            if (arrayList2.isEmpty()) {
                                                po5Var = po5.u;
                                                size2 = list.size();
                                                po5Var2 = null;
                                                po5Var3 = null;
                                                for (i2 = 0; i2 < size2; i2++) {
                                                    po5Var4 = ((ebd) list.get(i2)).b;
                                                    if (po5Var != null || e77.s(po5Var4.q, po5Var.q) >= 0) {
                                                        i4 = po5Var4.q;
                                                        if (e77.s(i4, i10) < 0) {
                                                            if (po5Var2 != null || e77.s(i4, po5Var2.q) > 0) {
                                                                po5Var2 = po5Var4;
                                                            }
                                                        } else if (e77.s(i4, i10) <= 0) {
                                                            po5Var2 = po5Var4;
                                                            po5Var3 = po5Var2;
                                                            if (po5Var3 != null) {
                                                                po5Var2 = po5Var3;
                                                            }
                                                            arrayList2 = new ArrayList(list.size());
                                                            size3 = list.size();
                                                            for (i3 = 0; i3 < size3; i3++) {
                                                                obj2 = list.get(i3);
                                                                if (e77.i(((ebd) obj2).b, po5Var2)) {
                                                                    arrayList2.add(obj2);
                                                                }
                                                            }
                                                        } else if (po5Var3 != null || e77.s(i4, po5Var3.q) < 0) {
                                                            po5Var3 = po5Var4;
                                                        }
                                                    }
                                                }
                                                if (po5Var3 != null) {
                                                    po5Var2 = po5Var3;
                                                }
                                                arrayList2 = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i3 < size3) {
                                                    obj2 = list.get(i3);
                                                    if (e77.i(((ebd) obj2).b, po5Var2)) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                            }
                                        } else if (po5Var14 == null || e77.s(i16, po5Var14.q) < 0) {
                                            po5Var14 = po5Var15;
                                        }
                                    }
                                }
                                if (po5Var14 != null) {
                                    po5Var13 = po5Var14;
                                }
                                arrayList2 = new ArrayList(list.size());
                                size = list.size();
                                while (i < size) {
                                    obj3 = list.get(i);
                                    if (e77.i(((ebd) obj3).b, po5Var13)) {
                                        arrayList2.add(obj3);
                                    }
                                }
                                if (arrayList2.isEmpty()) {
                                    po5Var = po5.u;
                                    size2 = list.size();
                                    po5Var2 = null;
                                    po5Var3 = null;
                                    while (i2 < size2) {
                                        po5Var4 = ((ebd) list.get(i2)).b;
                                        if (po5Var != null) {
                                            i4 = po5Var4.q;
                                            if (e77.s(i4, i10) < 0) {
                                                if (po5Var2 != null) {
                                                    po5Var2 = po5Var4;
                                                } else {
                                                    po5Var2 = po5Var4;
                                                }
                                            } else if (e77.s(i4, i10) <= 0) {
                                                po5Var2 = po5Var4;
                                                po5Var3 = po5Var2;
                                                if (po5Var3 != null) {
                                                    po5Var2 = po5Var3;
                                                }
                                                arrayList2 = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i3 < size3) {
                                                    obj2 = list.get(i3);
                                                    if (e77.i(((ebd) obj2).b, po5Var2)) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                            } else if (po5Var3 != null) {
                                                po5Var3 = po5Var4;
                                            } else {
                                                po5Var3 = po5Var4;
                                            }
                                        } else {
                                            i4 = po5Var4.q;
                                            if (e77.s(i4, i10) < 0) {
                                                if (po5Var2 != null) {
                                                    po5Var2 = po5Var4;
                                                } else {
                                                    po5Var2 = po5Var4;
                                                }
                                            } else if (e77.s(i4, i10) <= 0) {
                                                po5Var2 = po5Var4;
                                                po5Var3 = po5Var2;
                                                if (po5Var3 != null) {
                                                    po5Var2 = po5Var3;
                                                }
                                                arrayList2 = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i3 < size3) {
                                                    obj2 = list.get(i3);
                                                    if (e77.i(((ebd) obj2).b, po5Var2)) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                            } else if (po5Var3 != null) {
                                                po5Var3 = po5Var4;
                                            } else {
                                                po5Var3 = po5Var4;
                                            }
                                        }
                                    }
                                    if (po5Var3 != null) {
                                        po5Var2 = po5Var3;
                                    }
                                    arrayList2 = new ArrayList(list.size());
                                    size3 = list.size();
                                    while (i3 < size3) {
                                        obj2 = list.get(i3);
                                        if (e77.i(((ebd) obj2).b, po5Var2)) {
                                            arrayList2.add(obj2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ai2 ai2Var = ln5Var.a;
                    if (arrayList2.size() > 0) {
                        ebd ebdVar = (ebd) arrayList2.get(0);
                        ebdVar.getClass();
                        synchronized (((fvg) ai2Var.v)) {
                            sj0 sj0Var = new sj0(ebdVar);
                            rj0 rj0Var = (rj0) ((ch8) ai2Var.t).c(sj0Var);
                            if (rj0Var == null) {
                                rj0Var = (rj0) ((y3a) ai2Var.u).g(sj0Var);
                            }
                            if (rj0Var != null) {
                                objJ2 = rj0Var.a;
                            } else {
                                try {
                                    Context context = bvVar.q;
                                    if (ebdVar instanceof ebd) {
                                        Typeface typefaceF = bv3.F(ebdVar, context);
                                        objJ = Build.VERSION.SDK_INT >= 26 ? jki.a(typefaceF, ebdVar.c, context) : typefaceF;
                                    } else {
                                        objJ = null;
                                    }
                                } catch (Exception unused) {
                                    objJ = d2Var.j(qkiVar);
                                }
                                ai2Var.getClass();
                                sj0 sj0Var2 = new sj0(ebdVar);
                                synchronized (((fvg) ai2Var.v)) {
                                    try {
                                        if (objJ == null) {
                                            ((y3a) ai2Var.u).m(sj0Var2, new rj0(null));
                                        } else {
                                            ((ch8) ai2Var.t).d(sj0Var2, new rj0(objJ));
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                    break;
                                }
                                objJ2 = objJ;
                            }
                            break;
                        }
                        if (objJ2 == null) {
                            objJ2 = d2Var.j(qkiVar);
                        }
                        k3bVar = new k3b(null, ul8.U(qkiVar.d, objJ2, ebdVar, qkiVar.b, qkiVar.c));
                    } else {
                        k3bVar = new k3b(null, d2Var.j(qkiVar));
                    }
                    List list2 = (List) k3bVar.q;
                    Object obj10 = k3bVar.t;
                    if (list2 == null) {
                        skiVar2 = new ski(obj10, true);
                    } else {
                        yi0 yi0Var = new yi0(list2, obj10, qkiVar, ln5Var.a, gt5Var2, bvVar);
                        i53.A(ln5Var.b, null, lc3.v, new k6((Object) yi0Var, (ja3) null, (byte) 26), 1);
                        skiVar2 = new rki(yi0Var);
                    }
                }
                if (skiVar2 != 0) {
                    return skiVar2;
                }
                nkb nkbVar = (nkb) hn5Var.e.t;
                gn5 gn5Var2 = qkiVar.a;
                int i17 = qkiVar.c;
                po5 po5Var16 = qkiVar.b;
                if (gn5Var2 == null || (gn5Var2 instanceof ww3)) {
                    typefaceA = nkbVar.a(i17, po5Var16);
                } else {
                    if (!(gn5Var2 instanceof aw5)) {
                        if (gn5Var2 instanceof j88) {
                            typefaceA = ((j88) gn5Var2).b().v();
                        } else {
                            skiVar = null;
                        }
                        if (skiVar == null) {
                            return skiVar;
                        }
                        ds.r("Could not load font");
                        return null;
                    }
                    typefaceA = nkbVar.f((aw5) gn5Var2, po5Var16, i17);
                }
                skiVar = new ski(typefaceA, true);
                if (skiVar == null) {
                    return skiVar;
                }
                ds.r("Could not load font");
                return null;
            case 11:
                jhd jhdVar = (jhd) this.t;
                w16 w16Var = (w16) this.u;
                q16 q16Var = (q16) obj;
                q16Var.getClass();
                jhdVar.getClass();
                r16 r16Var = q16Var.a;
                r16Var.a = jhdVar;
                r16Var.k = hjg.u;
                q16Var.c(w16Var.b);
                w16Var.c(q16Var, 0.6f, 0.6f);
                r16Var.b = tz5.a(tz5.i, new ora(Float.valueOf(1.0f)), null, 503);
                q16Var.h(1.0f);
                if (w16Var.a) {
                    q16Var.k(0.17f);
                    q16Var.g(wl2.c(0.3f, -72057594037927936L));
                    q16Var.j(0.6f);
                }
                return woi.a;
            case 12:
                ((e76) this.t).u.removeCallbacks((xh1) this.u);
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ea6 ea6Var = (ea6) this.t;
                gy5 gy5Var = (gy5) this.u;
                ((kd4) obj).getClass();
                if (ea6Var != null) {
                    gy5Var.a.add(ea6Var);
                }
                return new cv0(ea6Var, gy5Var, b);
            case 14:
                ea6 ea6Var2 = (ea6) this.t;
                o1d o1dVar = (o1d) this.u;
                uhi uhiVar = (uhi) obj;
                uhiVar.getClass();
                x96 x96Var = uhiVar instanceof x96 ? (x96) uhiVar : null;
                if ((x96Var != null ? x96Var.I : null) == ea6Var2) {
                    o1dVar.q = x96Var;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 15:
                b1d b1dVar = (b1d) this.t;
                ei7 ei7Var = (ei7) this.u;
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                if (b1dVar != null) {
                    float f = b1dVar.a;
                    float f2 = b1dVar.b;
                    float f3 = b1dVar.c;
                    float f4 = b1dVar.d;
                    ai2 ai2VarE0 = ph4Var.E0();
                    long jO = ai2VarE0.O();
                    ai2VarE0.H().j();
                    try {
                        ((p26) ai2VarE0.t).h(f, f2, f3, f4, 1);
                        s06.J(ei7Var);
                    } finally {
                        lra.v(ai2VarE0, jO);
                    }
                } else {
                    s06.J(ei7Var);
                }
                return woi.a;
            case 16:
                x96 x96Var2 = (x96) this.t;
                lib libVar = (lib) this.u;
                kib kibVar = (kib) obj;
                kibVar.getClass();
                if (x96Var2.I.b.isEmpty() || x96Var2.G.m.isEmpty()) {
                    kibVar.g(libVar, 0, 0, 0.0f);
                } else {
                    kib.s(kibVar, libVar, 0, 0, null, 12);
                }
                return woi.a;
            case 17:
                gt5 gt5Var3 = (gt5) this.t;
                pna pnaVar = (pna) this.u;
                ina inaVar = (ina) obj;
                inaVar.getClass();
                gt5Var3.j(inaVar);
                pnaVar.j(inaVar);
                return woi.a;
            case 18:
                o07 o07Var = (o07) this.t;
                m07 m07Var = (m07) this.u;
                o07Var.a.b(m07Var);
                o07Var.b.setValue(Boolean.TRUE);
                return new cv0(o07Var, m07Var, b2);
            case 19:
                gl7 gl7Var = (gl7) this.t;
                uk7 uk7Var = (uk7) this.u;
                xv2 xv2VarB = gl7Var.b(((Integer) obj).intValue());
                int i18 = xv2VarB.t;
                List list3 = (List) xv2VarB.u;
                ArrayList arrayList4 = new ArrayList(list3.size());
                int size11 = list3.size();
                int i19 = 0;
                for (int i20 = 0; i20 < size11; i20++) {
                    int i21 = (int) ((x56) list3.get(i20)).a;
                    arrayList4.add(new k3b(Integer.valueOf(i18), new g63(uk7Var.a(i19, i21))));
                    i18++;
                    i19 += i21;
                }
                return arrayList4;
            case 20:
                ho7 ho7Var = (ho7) this.t;
                Object obj11 = this.u;
                ho7Var.u.i(obj11);
                return new cv0(ho7Var, obj11, (byte) 4);
            case 21:
                return new ho7((hkd) this.t, (Map) obj, (ekd) this.u);
            case 22:
                ss7 ss7Var = (ss7) this.t;
                ns7 ns7Var = (ns7) this.u;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                ms7 ms7Var = (ms7) entry.getKey();
                rs7 rs7Var = (rs7) entry.getValue();
                while (true) {
                    ds7 ds7Var = rs7Var.a;
                    ds7 ds7Var2 = ss7Var.i;
                    ArrayList arrayList5 = ss7Var.h;
                    if (ds7Var.compareTo(ds7Var2) < 0 && !ss7Var.g) {
                        ai2 ai2Var2 = ss7Var.c;
                        ai2Var2.getClass();
                        ms7Var.getClass();
                        if (((y3a) ai2Var2.t).c(ms7Var)) {
                            arrayList5.add(rs7Var.a);
                            as7 as7Var = cs7.Companion;
                            ds7 ds7Var3 = rs7Var.a;
                            as7Var.getClass();
                            ds7Var3.getClass();
                            int iOrdinal = ds7Var3.ordinal();
                            if (iOrdinal == 1) {
                                cs7Var = cs7.ON_CREATE;
                            } else if (iOrdinal != 2) {
                                cs7Var = iOrdinal != 3 ? null : cs7.ON_RESUME;
                            } else {
                                cs7Var = cs7.ON_START;
                            }
                            if (cs7Var == null) {
                                w46.r("no event up from ", rs7Var.a);
                                return null;
                            }
                            rs7Var.a(ns7Var, cs7Var);
                            vl2.B0(arrayList5);
                        }
                    }
                }
                return woi.a;
            case 23:
                q29 q29Var = (q29) this.t;
                hp8 hp8Var = (hp8) this.u;
                o29 o29Var = (o29) obj;
                o29Var.getClass();
                o29Var.a = q29Var;
                o29Var.b = hp8Var;
                return woi.a;
            case 24:
                File file = (File) this.t;
                vsb vsbVar = (vsb) this.u;
                woi woiVar2 = woi.a;
                if (e77.i((String) obj, file.getName())) {
                    Object objJ3 = vsbVar.j(woiVar2);
                    if (objJ3 instanceof i42) {
                        Object obj12 = ((j42) bf3.b0(ip4.q, new a0(vsbVar, skiVar2, (byte) 20))).a;
                    }
                }
                return woiVar2;
            case 25:
                ulh ulhVar = (ulh) this.t;
                ui uiVar = (ui) this.u;
                nn6 nn6Var = (nn6) obj;
                nn6Var.getClass();
                nn6Var.a(hlh.c, new iqd((Object) ulhVar, (byte) 14));
                nn6Var.a(hlh.a, new hnd(b3));
                nn6Var.a(hlh.b, new iqd((Object) uiVar, (byte) 15));
                return woi.a;
            case 26:
                ((p4g) this.t).l(null);
                ((vsb) this.u).j((m63) obj);
                return woi.a;
            case 27:
                bna bnaVar = (bna) this.t;
                lib libVar2 = (lib) this.u;
                kib kibVar2 = (kib) obj;
                boolean z2 = bnaVar.I;
                float f5 = bnaVar.G;
                if (z2) {
                    kib.m(kibVar2, libVar2, kibVar2.N0(f5), kibVar2.N0(bnaVar.H));
                } else {
                    kibVar2.g(libVar2, kibVar2.N0(f5), kibVar2.N0(bnaVar.H), 0.0f);
                }
                return woi.a;
            case 28:
                gt5 gt5Var4 = (gt5) this.t;
                pna pnaVar2 = (pna) this.u;
                gna gnaVar = (gna) obj;
                gnaVar.getClass();
                gt5Var4.j(gnaVar);
                pnaVar2.j(gnaVar);
                return woi.a;
            default:
                p1b p1bVar = (p1b) this.t;
                lib libVar3 = (lib) this.u;
                kib kibVar3 = (kib) obj;
                boolean z3 = p1bVar.K;
                float f6 = p1bVar.G;
                if (z3) {
                    kib.m(kibVar3, libVar3, kibVar3.N0(f6), kibVar3.N0(p1bVar.H));
                } else {
                    kibVar3.g(libVar3, kibVar3.N0(f6), kibVar3.N0(p1bVar.H), 0.0f);
                }
                return woi.a;
        }
    }

    public /* synthetic */ ju0(b1d b1dVar, ei7 ei7Var, j56 j56Var) {
        this.q = (byte) 15;
        this.t = b1dVar;
        this.u = ei7Var;
    }

    public /* synthetic */ ju0(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
