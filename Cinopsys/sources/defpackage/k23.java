package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k23 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ k23(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        boolean z;
        int i = 2;
        switch (this.q) {
            case 0:
                return ay2.Companion.serializer();
            case 1:
                return wx2.Companion.serializer();
            case 2:
                return ky2.Companion.serializer();
            case 3:
                return hy2.Companion.serializer();
            case 4:
                return ey2.Companion.serializer();
            case 5:
                return kx2.INSTANCE.serializer();
            case 6:
                return fx2.INSTANCE.serializer();
            case 7:
                return gx2.INSTANCE.serializer();
            case 8:
                return woi.a;
            case 9:
                return yc3.Companion.serializer();
            case 10:
                return bf3.n("com.revenuecat.purchases.paywalls.components.CountdownComponent.CountFrom", yc3.values(), new String[]{"days", "hours", "minutes"}, new Annotation[][]{null, null, null});
            case 11:
                return wh9.Companion.serializer();
            case 12:
                return wh9.Companion.serializer();
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return tl8.B("");
            case 14:
                il3[] il3VarArrValues = il3.values();
                il3VarArrValues.getClass();
                return new xs4("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.HelpPath.PathType", (Enum[]) il3VarArrValues);
            case 15:
                return bf3.n("com.revenuecat.purchases.customercenter.events.CustomerCenterDisplayMode", kl3.values(), new String[]{"full_screen"}, new Annotation[][]{null});
            case 16:
                return bf3.n("com.revenuecat.purchases.customercenter.events.CustomerCenterEventType", ml3.values(), new String[]{"customer_center_impression", "customer_center_survey_option_chosen"}, new Annotation[][]{null, null});
            case 17:
                int i2 = 12;
                ArrayList arrayList = new ArrayList(12);
                int i3 = 0;
                while (i3 < i2) {
                    float[] fArrV1 = new float[64];
                    for (int i4 = 0; i4 < 64; i4++) {
                        double d = (((double) (i4 / 2)) * 3.141592653589793d) / 16.0d;
                        fArrV1[i4] = (float) (0.6820000410079956d * (i4 % 2 == 0 ? Math.cos(d) : Math.sin(d)));
                    }
                    float[] fArr = hm3.a;
                    int i5 = 0;
                    while (i5 < i2) {
                        if (i5 != i3) {
                            int i6 = i5 * 3;
                            int i7 = i3 * 3;
                            float f = fArr[i6] - fArr[i7];
                            float f2 = fArr[i6 + 1] - fArr[i7 + 1];
                            float f3 = fArr[i6 + i] - fArr[i7 + i];
                            ArrayList arrayList2 = new ArrayList();
                            int length = fArrV1.length / i;
                            int i8 = 0;
                            while (i8 < length) {
                                int i9 = i8 << 1;
                                float f4 = fArrV1[i9];
                                float f5 = fArrV1[i9 + 1];
                                i8++;
                                int i10 = (i8 % length) << 1;
                                float f6 = fArrV1[i10];
                                float f7 = fArrV1[i10 + 1];
                                float f8 = ((f2 * f5) + (f * f4)) - f3;
                                float f9 = ((f2 * f7) + (f * f6)) - f3;
                                if (f8 <= 0.0f) {
                                    arrayList2.add(Float.valueOf(f4));
                                    arrayList2.add(Float.valueOf(f5));
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z != (f9 <= 0.0f)) {
                                    float f10 = f8 / (f8 - f9);
                                    arrayList2.add(Float.valueOf(((f6 - f4) * f10) + f4));
                                    arrayList2.add(Float.valueOf(((f7 - f5) * f10) + f5));
                                }
                            }
                            fArrV1 = ql2.v1(arrayList2);
                        }
                        i5++;
                        i2 = 12;
                        i = 2;
                    }
                    arrayList.add(fArrV1);
                    i3++;
                    i2 = 12;
                    i = 2;
                }
                return arrayList;
            case 18:
                return tl8.B(Boolean.FALSE);
            case 19:
                return new vrd("kotlinx.datetime.DateTimeUnit.DateBased", r1d.a(xt3.class), new kg2[]{r1d.a(zt3.class), r1d.a(bu3.class)}, new id7[]{hu3.a, bs9.a});
            case 20:
                return tl8.B(Boolean.FALSE);
            case 21:
            case 22:
            case 25:
                return Float.valueOf(0.0f);
            case 23:
                return new vrd("kotlinx.datetime.DateTimeUnit", r1d.a(eu3.class), new kg2[]{r1d.a(zt3.class), r1d.a(bu3.class), r1d.a(du3.class)}, new id7[]{hu3.a, bs9.a, k9h.a});
            case 24:
                i9e[] i9eVarArr = new i9e[0];
                if (xcg.X0("kotlinx.datetime.DayBased")) {
                    ds.i("Blank serial names are prohibited");
                    return null;
                }
                lg2 lg2Var = new lg2("kotlinx.datetime.DayBased");
                y47 y47Var = y47.a;
                lg2Var.a("days", y47.b, false);
                return new k9e("kotlinx.datetime.DayBased", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
            case 26:
                return tl8.B(Boolean.FALSE);
            case 27:
                return tl8.B(Boolean.FALSE);
            case 28:
                return tl8.B(Boolean.FALSE);
            default:
                z9h[] z9hVarArrValues = z9h.values();
                z9hVarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.ui.screens.profile.stats.TimePeriodTab", (Enum[]) z9hVarArrValues);
        }
    }
}
