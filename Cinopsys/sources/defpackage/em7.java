package defpackage;

import java.util.ArrayList;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class em7 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ Object u;

    public /* synthetic */ em7(long j, Object obj, byte b) {
        this.q = b;
        this.t = j;
        this.u = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws JSONException, InterruptedException {
        byte b = this.q;
        woi woiVar = woi.a;
        long j = this.t;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                fm7 fm7Var = (fm7) obj2;
                fm7Var.e(r47.c(((r47) ((yz) obj).d()).a, j));
                fm7Var.c.b();
                return woiVar;
            case 1:
                kad kadVar = (kad) obj;
                ee6.p(kadVar, j, "id", false);
                kadVar.h = edg.v0(kadVar.a.c(g49.Companion.serializer(), (g49) obj2));
                return woiVar;
            case 2:
                kad kadVar2 = (kad) obj;
                ee6.p(kadVar2, j, "id", false);
                kadVar2.h = edg.v0(kadVar2.a.c(tn8.Companion.serializer(), (tn8) obj2));
                return woiVar;
            case 3:
                kad kadVar3 = (kad) obj;
                ee6.p(kadVar3, j, "id", false);
                kadVar3.h = edg.v0(kadVar3.a.c(jw8.Companion.serializer(), (jw8) obj2));
                return woiVar;
            case 4:
                j56 j56Var = (j56) obj2;
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                long j2 = this.t;
                if (j2 != 16) {
                    ph4.H0(ph4Var, j2, 0L, 0L, 0.0f, null, 0, 126);
                }
                qt.t(ph4Var, j56Var);
                return woiVar;
            case 5:
                kad kadVar4 = (kad) obj;
                ee6.p(kadVar4, j, "listId", false);
                kadVar4.h = edg.v0(kadVar4.a.c(wef.Companion.serializer(), (wef) obj2));
                return woiVar;
            case 6:
                zwg zwgVar = (zwg) obj2;
                wwg wwgVar = (wwg) obj;
                wwgVar.getClass();
                final ArrayList arrayList = wwgVar.a;
                final ArrayList arrayList2 = wwgVar.b;
                wl2 wl2Var = zwgVar.c;
                wl2Var.getClass();
                long j3 = wl2Var.a;
                final long j4 = j3 != 16 ? j3 : j;
                final float fFloatValue = zwgVar.d.floatValue();
                return bv3.r(pr9.q, new gt5() { // from class: uwg
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        long j5;
                        float f;
                        ph4 ph4Var2 = (ph4) obj3;
                        ph4Var2.getClass();
                        ArrayList arrayList3 = arrayList;
                        int size = arrayList3.size();
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            j5 = j4;
                            f = fFloatValue;
                            if (i2 >= size) {
                                break;
                            }
                            int i3 = i2 + 1;
                            float fFloatValue2 = ((Number) arrayList3.get(i2)).floatValue();
                            ph4.x(ph4Var2, j5, ((long) Float.floatToRawIntBits(fFloatValue2)) & 4294967295L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var2.i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fFloatValue2)) & 4294967295L), f, 0, null, 0.0f, 496);
                            i2 = i3;
                        }
                        long j6 = j5;
                        float f2 = f;
                        ArrayList arrayList4 = arrayList2;
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj4 = arrayList4.get(i);
                            i++;
                            float fFloatValue3 = ((Number) obj4).floatValue();
                            long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(fFloatValue3)) << 32;
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fFloatValue3)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L)))) & 4294967295L);
                            ph4 ph4Var3 = ph4Var2;
                            long j7 = j6;
                            float f3 = f2;
                            ph4.x(ph4Var3, j7, jFloatToRawIntBits, jFloatToRawIntBits2, f3, 0, null, 0.0f, 496);
                            j6 = j7;
                            ph4Var2 = ph4Var3;
                            f2 = f3;
                        }
                        return woi.a;
                    }
                });
            case 7:
                kad kadVar5 = (kad) obj;
                ee6.p(kadVar5, j, "id", false);
                kadVar5.h = edg.v0(kadVar5.a.c(pri.Companion.serializer(), (pri) obj2));
                return woiVar;
            default:
                kad kadVar6 = (kad) obj;
                ee6.p(kadVar6, j, "id", false);
                kadVar6.h = edg.v0(kadVar6.a.c(q9d.Companion.serializer(), (q9d) obj2));
                return woiVar;
        }
    }

    public /* synthetic */ em7(Object obj, long j, byte b) {
        this.q = b;
        this.u = obj;
        this.t = j;
    }
}
