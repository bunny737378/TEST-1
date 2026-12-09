package defpackage;

import com.cinopsys.movieshows.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ut7 extends fu5 implements et5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut7(qza qzaVar, byte b) {
        super(0, qzaVar, qza.class, "onSupporterMedalOpened", "onSupporterMedalOpened()V", 0);
        this.z = b;
        switch (b) {
            case 21:
                super(0, qzaVar, qza.class, "onEditSheetDismiss", "onEditSheetDismiss()V", 0);
                break;
            case 22:
                super(0, qzaVar, qza.class, "onRemovePhoto", "onRemovePhoto()V", 0);
                break;
            case 23:
                super(0, qzaVar, qza.class, "onCoverRemoved", "onCoverRemoved()V", 0);
                break;
            case 24:
                super(0, qzaVar, qza.class, "onCoverAdjustCancelled", "onCoverAdjustCancelled()V", 0);
                break;
            case 25:
                super(0, qzaVar, qza.class, "onApplyCancel", "onApplyCancel()V", 0);
                break;
            case 26:
                super(0, qzaVar, qza.class, "onCropCancel", "onCropCancel()V", 0);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.et5
    public final Object b() {
        Object value;
        c5a c5aVar;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        Object value8;
        Object value9;
        zfa zfaVar;
        Object value10;
        zfa zfaVarA;
        Object value11;
        Object value12;
        Object value13;
        Object value14;
        Object value15;
        byte b = this.z;
        byte b2 = 2;
        byte b3 = 0;
        int i = 0;
        int i2 = 0;
        byte b4 = 3;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        Object obj = this.t;
        switch (b) {
            case 0:
                ((bu7) obj).e(true);
                return woiVar;
            case 1:
                ((bu7) obj).e(false);
                return woiVar;
            case 2:
                int i3 = MainActivity.M0;
                ((MainActivity) obj).w();
                return woiVar;
            case 3:
                mgg mggVar = (mgg) obj;
                mggVar.getClass();
                vc7 vc7Var = ef8.b;
                mggVar.e.n(null, Boolean.FALSE);
                mggVar.c.b(sp.a);
                return woiVar;
            case 4:
                ((fj9) obj).e();
                return woiVar;
            case 5:
                n5g n5gVar = ((f5a) obj).e;
                do {
                    value = n5gVar.getValue();
                    c5aVar = (c5a) value;
                } while (!n5gVar.i(value, c5a.a(c5aVar, null, null, null, null, !c5aVar.f, null, null, null, false, null, false, false, null, false, null, 65503)));
                return woiVar;
            case 6:
                n5g n5gVar2 = ((f5a) obj).e;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, c5a.a((c5a) value2, null, null, null, null, false, "", null, null, false, null, false, false, null, false, null, 65471)));
                return woiVar;
            case 7:
                f5a f5aVar = (f5a) obj;
                n5g n5gVar3 = f5aVar.e;
                qti qtiVar = ((c5a) n5gVar3.getValue()).h;
                if (qtiVar != null && !((c5a) n5gVar3.getValue()).m) {
                    String string = xcg.y1(((c5a) n5gVar3.getValue()).i).toString();
                    euh euhVar = ((c5a) n5gVar3.getValue()).k;
                    b3 = euhVar != null ? (byte) 1 : (byte) 0;
                    if (string.length() != 0 || b3 != 0) {
                        if (b3 != 0 || zr2.a(((xq2) f5aVar.c.b().t).c0(), string)) {
                            i53.A(e9e.r(f5aVar), null, null, new kd((byte) 29, (ja3) null, (Object) f5aVar, (Object) qtiVar, (Object) euhVar, string), 3);
                        } else {
                            do {
                                value3 = n5gVar3.getValue();
                            } while (!n5gVar3.i(value3, c5a.a((c5a) value3, null, null, null, null, false, null, null, null, false, null, false, false, null, false, "comment_min_words", 32767)));
                        }
                    }
                }
                return woiVar;
            case 8:
                n5g n5gVar4 = ((f5a) obj).e;
                do {
                    value4 = n5gVar4.getValue();
                } while (!n5gVar4.i(value4, c5a.a((c5a) value4, null, null, null, null, false, null, null, "", false, null, false, false, null, false, null, 63615)));
                return woiVar;
            case 9:
                f5a f5aVar2 = (f5a) obj;
                n5g n5gVar5 = f5aVar2.e;
                Long l = ((c5a) n5gVar5.getValue()).n;
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (!((c5a) n5gVar5.getValue()).o) {
                        i53.A(e9e.r(f5aVar2), null, null, new e5a(f5aVar2, jLongValue, null, (byte) 0), 3);
                    }
                }
                return woiVar;
            case 10:
                n5g n5gVar6 = ((f5a) obj).e;
                do {
                    value5 = n5gVar6.getValue();
                } while (!n5gVar6.i(value5, c5a.a((c5a) value5, null, null, null, null, false, null, null, null, false, null, false, false, null, false, null, 57343)));
                return woiVar;
            case 11:
                n5g n5gVar7 = ((l8a) obj).h;
                do {
                    value6 = n5gVar7.getValue();
                } while (!n5gVar7.i(value6, c8a.a((c8a) value6, null, null, null, null, null, null, 0, 0, 253)));
                return woiVar;
            case 12:
                l8a l8aVar = (l8a) obj;
                n5g n5gVar8 = l8aVar.h;
                fq1 fq1Var = ((c8a) n5gVar8.getValue()).b;
                if (fq1Var != null) {
                    ArrayList arrayList = fq1Var.d;
                    do {
                        value7 = n5gVar8.getValue();
                    } while (!n5gVar8.i(value7, c8a.a((c8a) value7, null, null, null, null, null, null, 0, 0, 253)));
                    Set setD1 = ql2.D1(arrayList);
                    int iOrdinal = fq1Var.a.ordinal();
                    if (iOrdinal == 0) {
                        ArrayList arrayListI = l8aVar.i();
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayListI.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayListI.get(i4);
                            i4++;
                            mx6 mx6Var = ((yk0) ((k3b) obj2).q).o;
                            if (mx6Var == null || !mx6Var.isEmpty()) {
                                Iterator<E> it = mx6Var.iterator();
                                while (it.hasNext()) {
                                    if (setD1.contains((String) it.next())) {
                                        arrayList2.add(obj2);
                                    }
                                    break;
                                }
                            }
                        }
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList2.get(i2);
                            i2++;
                            k3b k3bVar = (k3b) obj3;
                            l8aVar.e((yk0) k3bVar.q, ((mfg) k3bVar.t).a);
                        }
                    } else if (iOrdinal == 1) {
                        l8aVar.q(arrayList);
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size3 = arrayList.size();
                        while (i < size3) {
                            Object obj4 = arrayList.get(i);
                            i++;
                            oqi oqiVar = (oqi) l8aVar.k.get((String) obj4);
                            if (oqiVar != null) {
                                arrayList3.add(oqiVar);
                            }
                        }
                        l8aVar.o(arrayList3);
                    }
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((l8a) obj).g();
                return woiVar;
            case 14:
                l8a l8aVar2 = (l8a) obj;
                p4g p4gVar = l8aVar2.m;
                if (p4gVar != null) {
                    p4gVar.l(null);
                }
                n5g n5gVar9 = l8aVar2.h;
                do {
                    value8 = n5gVar9.getValue();
                } while (!n5gVar9.i(value8, c8a.a((c8a) value8, null, null, null, null, null, null, 0, 0, 247)));
                return woiVar;
            case 15:
                n5g n5gVar10 = ((ega) obj).g;
                do {
                    value9 = n5gVar10.getValue();
                    zfaVar = (zfa) value9;
                } while (!n5gVar10.i(value9, zfa.a(zfaVar, null, null, null, !zfaVar.e, null, null, 0, null, false, 1007)));
                return woiVar;
            case 16:
                n5g n5gVar11 = ((ega) obj).g;
                do {
                    value10 = n5gVar11.getValue();
                    zfaVarA = zfa.a((zfa) value10, null, null, null, false, "", null, 0, null, false, 991);
                } while (!n5gVar11.i(value10, zfa.a(zfaVarA, null, ega.e(zfaVarA), null, false, null, null, 0, null, false, 1021)));
                return woiVar;
            case 17:
                ega egaVar = (ega) obj;
                n5g n5gVar12 = egaVar.g;
                bea beaVar = ((zfa) n5gVar12.getValue()).i;
                if (beaVar != null) {
                    do {
                        value11 = n5gVar12.getValue();
                    } while (!n5gVar12.i(value11, zfa.a((zfa) value11, null, null, null, false, null, null, 0, null, true, 511)));
                    i53.A(e9e.r(egaVar), null, null, new bga(egaVar, beaVar, ja3Var, b3), 3);
                }
                return woiVar;
            case 18:
                n5g n5gVar13 = ((ega) obj).g;
                do {
                    value12 = n5gVar13.getValue();
                } while (!n5gVar13.i(value12, zfa.a((zfa) value12, null, null, null, false, null, null, 0, null, false, 767)));
                return woiVar;
            case 19:
                ((qza) obj).q();
                return woiVar;
            case 20:
                qza qzaVar = (qza) obj;
                qzaVar.getClass();
                i53.A(e9e.r(qzaVar), null, null, new iza(b4, ja3Var, qzaVar), 3);
                return woiVar;
            case 21:
                ((qza) obj).r();
                return woiVar;
            case 22:
                qza qzaVar2 = (qza) obj;
                qzaVar2.getClass();
                i53.A(e9e.r(qzaVar2), null, null, new iza(b2, ja3Var, qzaVar2), 3);
                return woiVar;
            case 23:
                qza qzaVar3 = (qza) obj;
                qzaVar3.getClass();
                qzaVar3.p(eub.q, null);
                return woiVar;
            case 24:
                qza qzaVar4 = (qza) obj;
                LinkedHashMap linkedHashMap = qzaVar4.a0;
                if (linkedHashMap != null) {
                    qzaVar4.a0 = null;
                    i53.A(e9e.r(qzaVar4), null, null, new ji((byte) 8, ja3Var, (Object) linkedHashMap, (Object) qzaVar4), 3);
                }
                return woiVar;
            case 25:
                ((qza) obj).o();
                return woiVar;
            case 26:
                n5g n5gVar14 = ((qza) obj).L;
                do {
                    value13 = n5gVar14.getValue();
                } while (!n5gVar14.i(value13, pxa.a((pxa) value13, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -65, -1, 33554431)));
                return woiVar;
            case 27:
                vgb vgbVar = (vgb) obj;
                n5g n5gVar15 = vgbVar.k;
                Integer num = ((rgb) n5gVar15.getValue()).e;
                if (num != null) {
                    i53.A(e9e.r(vgbVar), null, null, new au7(vgbVar, num.intValue(), !((rgb) n5gVar15.getValue()).d, null, (byte) 2), 3);
                }
                return woiVar;
            case 28:
                n5g n5gVar16 = ((vgb) obj).k;
                do {
                    value14 = n5gVar16.getValue();
                } while (!n5gVar16.i(value14, rgb.a((rgb) value14, null, false, null, false, null, null, false, false, false, false, false, false, null, 6143)));
                return woiVar;
            default:
                vgb vgbVar2 = (vgb) obj;
                n5g n5gVar17 = vgbVar2.k;
                String str = ((rgb) n5gVar17.getValue()).f;
                if (str != null) {
                    do {
                        value15 = n5gVar17.getValue();
                    } while (!n5gVar17.i(value15, rgb.a((rgb) value15, null, false, null, false, null, null, false, false, false, false, false, false, null, 6143)));
                    i53.A(e9e.r(vgbVar2), null, null, new nq6((byte) 26, (ja3) null, vgbVar2, str), 3);
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ut7(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.z = b;
    }
}
