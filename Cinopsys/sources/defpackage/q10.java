package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q10 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ q10(byte b) {
        this.q = b;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x031c  */
    @Override // defpackage.et5
    public final Object b() {
        double d;
        byte b = this.q;
        woi woiVar = woi.a;
        float f = 0.0f;
        int i = 1;
        float f2 = 1.0f;
        int i2 = 0;
        switch (b) {
            case 0:
                return woiVar;
            case 1:
                return null;
            case 2:
            case 4:
            case 6:
                return Float.valueOf(1.0f);
            case 3:
                return null;
            case 5:
                return woiVar;
            case 7:
                return tl8.B(Boolean.FALSE);
            case 8:
                return wh9.Companion.serializer();
            case 9:
                return dw6.Companion.serializer();
            case 10:
                return tl8.B(Boolean.FALSE);
            case 11:
                List<String> list = xj0.b;
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                for (String str : list) {
                    ew ewVarS = d77.s((float[]) jk8.R(str, (Map) qk0.a.getValue()), 1.0f);
                    ewVarS.n(1);
                    arrayList.add(new k3b(str, ewVarS));
                }
                return arrayList;
            case 12:
                Map map = xj0.c;
                LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    String str2 = (String) entry.getValue();
                    Float fValueOf = Float.valueOf(f2);
                    str2.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    m1d m1dVar = new m1d();
                    char c = ' ';
                    double d2 = 0.0d;
                    double d3 = 0.0d;
                    double d4 = 0.0d;
                    double d5 = 0.0d;
                    boolean z = true;
                    while (true) {
                        qk0.c(m1dVar, str2);
                        f = f;
                        if (m1dVar.q < str2.length()) {
                            char cCharAt = str2.charAt(m1dVar.q);
                            if (Character.isLetter(cCharAt)) {
                                m1dVar.q++;
                                if (cCharAt == 'Z' || cCharAt == 'z') {
                                    arrayList2.add(Float.valueOf(4.0f));
                                    d2 = d3;
                                    d5 = d4;
                                }
                                c = cCharAt;
                                z = true;
                            } else {
                                double dB = qk0.b(m1dVar, str2);
                                double dB2 = qk0.b(m1dVar, str2);
                                if (Character.isLowerCase(c)) {
                                    d2 += dB;
                                    d = d5 + dB2;
                                } else {
                                    d2 = dB;
                                    d = dB2;
                                }
                                Iterator it2 = it;
                                if (c == 'L') {
                                    arrayList2.addAll(bn1.O(fValueOf, Float.valueOf((float) d2), Float.valueOf((float) d)));
                                } else {
                                    if (c != 'M') {
                                        if (c == 'l') {
                                            arrayList2.addAll(bn1.O(fValueOf, Float.valueOf((float) d2), Float.valueOf((float) d)));
                                        } else if (c != 'm') {
                                            throw new IllegalArgumentException("path command '" + c + "' is not in the generator's grammar");
                                        }
                                    }
                                    if (z) {
                                        arrayList2.addAll(bn1.O(Float.valueOf(f), Float.valueOf((float) d2), Float.valueOf((float) d)));
                                        d4 = d;
                                        d3 = d2;
                                    } else {
                                        arrayList2.addAll(bn1.O(fValueOf, Float.valueOf((float) d2), Float.valueOf((float) d)));
                                    }
                                }
                                z = false;
                                it = it2;
                                str2 = str2;
                                d5 = d;
                            }
                        }
                    }
                    linkedHashMap.put(key, ql2.v1(arrayList2));
                    f2 = 1.0f;
                    f = f;
                    it = it;
                }
                return linkedHashMap;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Map map2 = (Map) qk0.a.getValue();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(map2.size()));
                for (Map.Entry entry2 : map2.entrySet()) {
                    Object key2 = entry2.getKey();
                    float[] fArr = (float[]) entry2.getValue();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < fArr.length) {
                        float f3 = fArr[i3];
                        if (f3 == 0.0f) {
                            if (!arrayList4.isEmpty()) {
                                arrayList3.add(ql2.v1(arrayList4));
                            }
                            arrayList4 = bn1.h(Float.valueOf(fArr[i3 + 1]), Float.valueOf(fArr[i3 + 2]));
                        } else if (f3 == 1.0f) {
                            arrayList4.add(Float.valueOf(fArr[i3 + 1]));
                            arrayList4.add(Float.valueOf(fArr[i3 + 2]));
                        } else {
                            i3++;
                        }
                        i3 += 3;
                    }
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(ql2.v1(arrayList4));
                    }
                    linkedHashMap2.put(key2, arrayList3);
                }
                return linkedHashMap2;
            case 14:
                return wv0.Companion.serializer();
            case 15:
                return new h1g(5620469498617266176L);
            case 16:
                return new c4b(eqc.t.b());
            case 17:
                return i11.Companion.serializer();
            case 18:
                return m11.Companion.serializer();
            case 19:
                return s11.Companion.serializer();
            case 20:
                double d6 = w71.g;
                double d7 = w71.f;
                double[] dArr = w71.e;
                int length = dArr.length / 2;
                int i4 = length * 5;
                double[] dArr2 = new double[i4];
                int i5 = 0;
                while (i5 < length) {
                    int i6 = i5 << 1;
                    double d8 = dArr[i6];
                    double d9 = dArr[i6 + 1];
                    int i7 = i5 + 1;
                    int i8 = (i7 % length) << 1;
                    double d10 = dArr[i8] - d8;
                    double d11 = dArr[i8 + 1] - d9;
                    int i9 = i5 * 5;
                    dArr2[i9] = d8;
                    dArr2[i9 + 1] = d9;
                    dArr2[i9 + 2] = d10;
                    dArr2[i9 + 3] = d11;
                    dArr2[i9 + 4] = (d11 * d11) + (d10 * d10);
                    i5 = i7;
                }
                float[] fArr2 = new float[160000];
                int i10 = 0;
                while (true) {
                    if (i10 >= 400) {
                        return fArr2;
                    }
                    double d12 = -d7;
                    double d13 = (((double) i10) * d6) + d12;
                    int i11 = i2;
                    for (int i12 = 400; i11 < i12; i12 = 400) {
                        double d14 = d12;
                        double d15 = (((double) i11) * d6) + d14;
                        double d16 = 1.0E9d;
                        int i13 = i2;
                        int i14 = i13;
                        while (i13 < i4) {
                            double d17 = dArr2[i13];
                            double d18 = dArr2[i13 + 1];
                            double d19 = dArr2[i13 + 2];
                            double d20 = dArr2[i13 + 3];
                            double d21 = d15 - d17;
                            double d22 = d13 - d18;
                            double dS = zsk.s(((d22 * d20) + (d21 * d19)) / dArr2[i13 + 4], 0.0d, 1.0d);
                            double d23 = d21 - (d19 * dS);
                            double d24 = d22 - (dS * d20);
                            double d25 = (d24 * d24) + (d23 * d23);
                            if (d25 < d16) {
                                d16 = d25;
                            }
                            if (d18 > d13) {
                                i2 = i;
                            }
                            if (d18 + d20 <= d13) {
                                i = 0;
                            }
                            if (i2 != i && d15 < ((d19 * d22) / d20) + d17) {
                                i14 ^= 1;
                            }
                            i13 += 5;
                            i = i;
                            i2 = 0;
                        }
                        int i15 = i;
                        fArr2[(i10 * 400) + i11] = (float) (((double) (i14 != 0 ? -1 : i15)) * Math.sqrt(d16));
                        i11++;
                        d12 = d14;
                        i = i15;
                        i2 = 0;
                    }
                    i10++;
                    i2 = 0;
                }
                break;
            case 21:
                return o81.b();
            case 22:
                return null;
            case 23:
                return new xs4("com.cinopsys.movieshows.ui.navigation.BlockedUsersKey", qj1.INSTANCE, new Annotation[0]);
            case 24:
                return 2;
            case 25:
                return new le0(f6g.a);
            case 26:
                return new bka(ny2.Companion.serializer(w4b.a));
            case 27:
                return new xs4("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.CloseWorkflow", lq1.INSTANCE, new Annotation[0]);
            case 28:
                return new xs4("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.NavigateBack", nq1.INSTANCE, new Annotation[0]);
            default:
                return mr1.Companion.serializer();
        }
    }
}
