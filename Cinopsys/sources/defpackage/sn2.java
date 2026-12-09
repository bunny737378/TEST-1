package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sn2 implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ sn2(et5 et5Var, xn2 xn2Var, ArrayList arrayList, float f, ArrayList arrayList2, eo2 eo2Var, t8g t8gVar, Integer num, e4a e4aVar, zz zzVar, on2 on2Var) {
        this.u = et5Var;
        this.v = xn2Var;
        this.w = arrayList;
        this.t = f;
        this.x = arrayList2;
        this.y = eo2Var;
        this.z = t8gVar;
        this.A = num;
        this.B = e4aVar;
        this.C = zzVar;
        this.D = on2Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ef  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        long j;
        boolean z;
        gt5 gt5Var;
        sr9 sr9Var;
        gt5 gt5Var2;
        String str;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.D;
        Object obj3 = this.C;
        Object obj4 = this.B;
        Object obj5 = this.A;
        Object obj6 = this.z;
        Object obj7 = this.y;
        Object obj8 = this.x;
        Object obj9 = this.w;
        Object obj10 = this.v;
        float f = this.t;
        Object obj11 = this.u;
        switch (b) {
            case 0:
                xn2 xn2Var = (xn2) obj10;
                eh7 eh7Var = xn2Var.j;
                float f2 = xn2Var.b;
                float f3 = xn2Var.c;
                ArrayList arrayList = (ArrayList) obj9;
                ArrayList arrayList2 = (ArrayList) obj8;
                on2 on2Var = (on2) obj2;
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                float fFloatValue = ((Number) ((et5) obj11).b()).floatValue();
                un2 un2Var = new un2((eo2) obj7, (t8g) obj6, (Integer) obj5, (e4a) obj4, (zz) obj3);
                on2 on2Var2 = xn2Var.a;
                float f4 = xn2Var.d;
                float f5 = xn2Var.e;
                float f6 = on2Var2.a;
                float f7 = on2Var2.b;
                float f8 = f6 + f7;
                float[] fArr = xn2Var.h;
                int length = fArr.length;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                ai2 ai2VarE0 = ph4Var.E0();
                long jO = ai2VarE0.O();
                ai2VarE0.H().j();
                try {
                    ((p26) ai2VarE0.t).h(0.0f, 0.0f, fIntBitsToFloat, f8, 1);
                    int i = 0;
                    int i2 = 0;
                    for (int length2 = fArr.length; i2 < length2; length2 = length2) {
                        int i3 = i + 1;
                        float fG0 = fArr[i2] * yy1.G0(fFloatValue, i, length);
                        if (fG0 > 0.0f) {
                            ph4.H(ph4Var, ((wl2) un2Var.j(Integer.valueOf(i))).a, (((long) Float.floatToRawIntBits(yy1.L(((i + 0.5f) * f3) - (f4 / 2.0f), f4, f2, eh7Var))) << 32) | (((long) Float.floatToRawIntBits(f8 - fG0)) & 4294967295L), (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(fG0 + f5)) & 4294967295L), (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), null, 0.0f, 240);
                        }
                        i2++;
                        i = i3;
                        length = length;
                        arrayList = arrayList;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    ArrayList arrayList4 = arrayList;
                    lra.v(ai2VarE0, jO);
                    wl2 wl2Var = xn2Var.i;
                    List list = xn2Var.g;
                    if (wl2Var != null) {
                        long j2 = wl2Var.a;
                        float f9 = f6 + f7;
                        int i4 = 0;
                        for (Object obj12 : list) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            if (((Number) obj12).floatValue() <= 0.0f) {
                                float fG1 = yy1.G0(fFloatValue, i4, list.size()) * xn2Var.f;
                                j = j2;
                                ph4.H0(ph4Var, j, (((long) Float.floatToRawIntBits(yy1.L(((i4 + 0.5f) * f3) - (f4 / 2.0f), f4, f2, eh7Var))) << 32) | (((long) Float.floatToRawIntBits(f9 - fG1)) & 4294967295L), (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(fG1)) & 4294967295L), 0.0f, null, 0, 120);
                            } else {
                                j = j2;
                            }
                            i4 = i5;
                            eh7Var = eh7Var;
                            f9 = f9;
                            j2 = j;
                        }
                    }
                    int length3 = fArr.length;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj13 = arrayList4.get(i6);
                        i6++;
                        nib nibVar = (nib) obj13;
                        float fG2 = yy1.G0(fFloatValue, nibVar.a, length3);
                        float f10 = ((f6 + f7) - (fArr[nibVar.a] * fG2)) - f;
                        u4h u4hVar = nibVar.b;
                        nal.k(ph4Var, u4hVar, nibVar.d, (((long) Float.floatToRawIntBits(nibVar.c)) << 32) | (((long) Float.floatToRawIntBits(f10 - ((int) (u4hVar.c & 4294967295L)))) & 4294967295L), fG2, null, 240);
                    }
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj14 = arrayList3.get(i7);
                        i7++;
                        nib nibVar2 = (nib) obj14;
                        nal.k(ph4Var, nibVar2.b, nibVar2.d, (((long) Float.floatToRawIntBits(nibVar2.c)) << 32) | (((long) Float.floatToRawIntBits(on2Var.a + on2Var.b + f)) & 4294967295L), 0.0f, null, 248);
                    }
                    return woiVar;
                } catch (Throwable th) {
                    lra.v(ai2VarE0, jO);
                    throw th;
                }
            default:
                bgb bgbVar = (bgb) obj11;
                gt5 gt5Var3 = (gt5) obj9;
                gt5 gt5Var4 = (gt5) obj8;
                ad5 ad5Var = (ad5) obj7;
                ea6 ea6Var = (ea6) obj6;
                sr9 sr9Var2 = (sr9) obj5;
                mzf mzfVar = (mzf) obj4;
                gt5 gt5Var5 = (gt5) obj3;
                gt5 gt5Var6 = (gt5) obj2;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7.t0(mn7Var, "header", new cz2(-18079838, true, new ug2(bgbVar, f, (gt5) obj10, (byte) 1)), 2);
                String str2 = bgbVar.k;
                boolean z2 = bgbVar.e;
                if (str2 != null) {
                    if (xcg.X0(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        mn7.t0(mn7Var, "note", new cz2(-1478378878, true, new kp2((byte) 3, gt5Var3, str2)), 2);
                    }
                }
                teb tebVar = bgbVar.c;
                if (tebVar == null || (str = tebVar.c) == null || xcg.X0(str)) {
                    z = true;
                } else {
                    z = true;
                    mn7.t0(mn7Var, "biography", new cz2(653533438, true, new vh((Object) str, (Object) bgbVar, (Object) gt5Var3, (Object) gt5Var4, (byte) 25)), 2);
                }
                mn7.t0(mn7Var, "filters", new cz2(-877242983, z, new vh(bgbVar, gt5Var3, ad5Var, ea6Var)), 2);
                if (z2) {
                    mn7.t0(mn7Var, "filmography_loading", new cz2(-971254595, z, new t6((Object) sr9Var2, (byte) 25)), 2);
                } else {
                    v2 v2VarC = bgbVar.c();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj15 : v2VarC) {
                        Integer num = ((gc5) obj15).c;
                        if (num != null) {
                            gu3 gu3Var = gu3.a;
                            if (num.intValue() > gu3.e()) {
                                num = null;
                            }
                        } else {
                            num = null;
                        }
                        Object objV = linkedHashMap.get(num);
                        if (objV == null) {
                            objV = cg5.v(linkedHashMap, num);
                        }
                        ((List) objV).add(obj15);
                    }
                    for (Map.Entry entry : jk8.b0(ql2.n1(jk8.Z(linkedHashMap), new c49((byte) 15))).entrySet()) {
                        Integer num2 = (Integer) entry.getKey();
                        List list2 = (List) entry.getValue();
                        Object obj16 = mzfVar.get(num2);
                        if (obj16 == null) {
                            obj16 = Boolean.TRUE;
                            mzfVar.put(num2, obj16);
                        }
                        boolean zBooleanValue = ((Boolean) obj16).booleanValue();
                        sr9 sr9Var3 = sr9Var2;
                        mn7Var.w0("year_" + num2, null, new cz2(679749549, z, new fxa(num2, list2, sr9Var3, zBooleanValue, mzfVar)));
                        if (zBooleanValue) {
                            gt5Var2 = gt5Var5;
                            gt5Var = gt5Var6;
                            sr9Var = sr9Var3;
                            mn7.t0(mn7Var, "grid_" + num2, new cz2(-1291724676, z, new vh((Object) list2, (Object) gt5Var2, (Object) gt5Var, (Object) sr9Var3, (byte) 27)), 2);
                        } else {
                            gt5Var = gt5Var6;
                            sr9Var = sr9Var3;
                            gt5Var2 = gt5Var5;
                        }
                        sr9Var2 = sr9Var;
                        gt5Var5 = gt5Var2;
                        gt5Var6 = gt5Var;
                    }
                    sr9 sr9Var4 = sr9Var2;
                    if (bgbVar.c().isEmpty() && !z2) {
                        mn7.t0(mn7Var, "empty", new cz2(1205011809, z, new k08((Object) sr9Var4, (Object) bgbVar, (byte) 14)), 2);
                    }
                }
                return woiVar;
        }
    }

    public /* synthetic */ sn2(bgb bgbVar, float f, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, ad5 ad5Var, ea6 ea6Var, sr9 sr9Var, mzf mzfVar, gt5 gt5Var4, gt5 gt5Var5) {
        this.u = bgbVar;
        this.t = f;
        this.v = gt5Var;
        this.w = gt5Var2;
        this.x = gt5Var3;
        this.y = ad5Var;
        this.z = ea6Var;
        this.A = sr9Var;
        this.B = mzfVar;
        this.C = gt5Var4;
        this.D = gt5Var5;
    }
}
