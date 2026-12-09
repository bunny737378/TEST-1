package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hl7 implements ut5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ hl7(byte b) {
        this.q = b;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x01e2 A[LOOP:1: B:41:0x01a5->B:51:0x01e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e5 A[SYNTHETIC] */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = 1;
        switch (this.q) {
            case 0:
                ml7 ml7Var = (ml7) obj2;
                return bn1.O(Integer.valueOf(((c4b) ml7Var.c.b).h()), Integer.valueOf(((c4b) ml7Var.c.c).h()));
            case 1:
                Map mapD = ((ho7) obj2).d();
                if (mapD.isEmpty()) {
                    return null;
                }
                return mapD;
            case 2:
                ((wg8) obj2).q = new wh7((ci7) obj, b);
                return woi.a;
            case 3:
                bw7 bw7Var = (bw7) obj;
                bw7 bw7Var2 = (bw7) obj2;
                bw7Var.getClass();
                bw7Var2.getClass();
                return Boolean.valueOf(e77.i(bw7Var.a, bw7Var2.a));
            case 4:
                bw7 bw7Var3 = (bw7) obj;
                bw7 bw7Var4 = (bw7) obj2;
                bw7Var3.getClass();
                bw7Var4.getClass();
                return Boolean.valueOf(e77.i(bw7Var3.a, bw7Var4.a));
            case 5:
                bw7 bw7Var5 = (bw7) obj;
                bw7Var5.getClass();
                return Boolean.valueOf(e77.i(bw7Var5.a, obj2));
            case 6:
                bw7 bw7Var6 = (bw7) obj;
                bw7Var6.getClass();
                return Boolean.valueOf(e77.i(bw7Var6.a, obj2));
            case 7:
                ((cw7) obj).getClass();
                ((cw7) obj2).getClass();
                return Boolean.TRUE;
            case 8:
                ((cw7) obj).getClass();
                ((cw7) obj2).getClass();
                return Boolean.TRUE;
            case 9:
                return (Float) ((whc) obj2).a.d();
            case 10:
                kg2 kg2Var = (kg2) obj;
                kg2 kg2Var2 = (kg2) obj2;
                kg2Var.getClass();
                kg2Var2.getClass();
                return bjb.q("A required DAO return type converter (", zr4.H(kg2Var), ") for ", zr4.H(kg2Var2), " is missing in the database configuration.");
            case 11:
                kg2 kg2Var3 = (kg2) obj;
                kg2 kg2Var4 = (kg2) obj2;
                kg2Var3.getClass();
                kg2Var4.getClass();
                return bjb.q("A required column type converter (", zr4.H(kg2Var3), ") for ", zr4.H(kg2Var4), " is missing in the database configuration.");
            case 12:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ekd ekdVar = (ekd) obj2;
                y3a y3aVar = ekdVar.t;
                Map map = ekdVar.q;
                Object[] objArr = y3aVar.b;
                Object[] objArr2 = y3aVar.c;
                long[] jArr = y3aVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    map.put(objArr[i4], ((hkd) objArr2[i4]).d());
                                }
                                j >>= 8;
                            }
                            if (i2 == 8) {
                                if (i != length) {
                                    i++;
                                }
                            }
                        } else if (i != length) {
                            i++;
                        }
                    }
                }
                Collection collectionValues = map.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (((Map) it.next()).isEmpty()) {
                        it.remove();
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 14:
                return obj2;
            case 15:
                b40 b40Var = (b40) obj2;
                return bn1.h(b40Var.t, knd.a(b40Var.q, knd.a, (bkd) obj));
            case 16:
                bkd bkdVar = (bkd) obj;
                a5h a5hVar = (a5h) obj2;
                f2g f2gVarD = a5hVar.d();
                pq6 pq6Var = knd.i;
                return bn1.h(knd.a(f2gVarD, pq6Var, bkdVar), knd.a(a5hVar.a(), pq6Var, bkdVar), knd.a(a5hVar.b(), pq6Var, bkdVar), knd.a(a5hVar.c(), pq6Var, bkdVar));
            case 17:
                return Integer.valueOf(((j0h) obj2).a);
            case 18:
                f4h f4hVar = (f4h) obj2;
                return bn1.h(Float.valueOf(f4hVar.a), Float.valueOf(f4hVar.b));
            case 19:
                bkd bkdVar2 = (bkd) obj;
                h4h h4hVar = (h4h) obj2;
                e6h e6hVar = new e6h(h4hVar.a);
                jnd jndVar = knd.w;
                return bn1.h(knd.a(e6hVar, jndVar, bkdVar2), knd.a(new e6h(h4hVar.b), jndVar, bkdVar2));
            case 20:
                return ((qsi) obj2).a();
            case 21:
                return Integer.valueOf(((po5) obj2).q);
            case 22:
                bkd bkdVar3 = (bkd) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList.add(knd.a((a40) list.get(i5), knd.b, bkdVar3));
                }
                return arrayList;
            case 23:
                return Float.valueOf(((ge1) obj2).a);
            case 24:
                h5h h5hVar = (h5h) obj2;
                return bn1.h(Integer.valueOf((int) (h5hVar.a >> 32)), Integer.valueOf((int) (h5hVar.a & 4294967295L)));
            case 25:
                bkd bkdVar4 = (bkd) obj;
                wie wieVar = (wie) obj2;
                return bn1.h(knd.a(new wl2(wieVar.a), knd.q, bkdVar4), knd.a(new rma(wieVar.b), knd.y, bkdVar4), Float.valueOf(wieVar.c));
            case 26:
                return Integer.valueOf(((xyg) obj2).a);
            case 27:
                return Integer.valueOf(((n0h) obj2).a);
            case 28:
                return Integer.valueOf(((fr6) obj2).a);
            default:
                return Integer.valueOf(((fo5) obj2).a);
        }
    }
}
