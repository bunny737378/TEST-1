package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dbg {
    public static final int[] a = {7, 30, 100, 365};
    public static final okb b = new okb(26);
    public static final String[] c = {"ga_conversion", "engagement_time_msec", "exposure_time", "ad_event_id", "ad_unit_id", "ga_error", "ga_error_value", "ga_error_length", "ga_event_origin", "ga_screen", "ga_screen_class", "ga_screen_id", "ga_previous_screen", "ga_previous_class", "ga_previous_id", "manual_tracking", "message_device_time", "message_id", "message_name", "message_time", "message_tracking_id", "message_type", "previous_app_version", "previous_os_version", "topic", "update_with_analytics", "previous_first_open_count", "system_app", "system_app_update", "previous_install_count", "ga_event_id", "ga_extra_params_ct", "ga_group_name", "ga_list_length", "ga_index", "ga_event_name", "campaign_info_source", "cached_campaign", "deferred_analytics_collection", "ga_session_number", "ga_session_id", "campaign_extra_referrer", "app_in_background", "firebase_feature_rollouts", "customer_type", "firebase_conversion", "firebase_error", "firebase_error_value", "firebase_error_length", "firebase_event_origin", "firebase_screen", "firebase_screen_class", "firebase_screen_id", "firebase_previous_screen", "firebase_previous_class", "firebase_previous_id", "session_number", "session_id"};
    public static final String[] d = {"_c", "_et", "_xt", "_aeid", "_ai", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_mst", "_ndt", "_nmid", "_nmn", "_nmt", "_nmtid", "_nmc", "_pv", "_po", "_nt", "_uwa", "_pfo", "_sys", "_sysu", "_pin", "_eid", "_epc", "_gn", "_ll", "_i", "_en", "_cis", "_cc", "_dac", "_sno", "_sid", "_cer", "_aib", "_ffr", "_ct", "_c", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_sno", "_sid"};
    public static final String[] e = {"items"};
    public static final String[] f = {"affiliation", "coupon", "creative_name", "creative_slot", "currency", "_ct", "discount", "index", "item_id", "item_brand", "item_category", "item_category2", "item_category3", "item_category4", "item_category5", "item_list_name", "item_list_id", "item_name", "item_variant", "location_id", "payment_type", "price", "promotion_id", "promotion_name", "quantity", "shipping", "shipping_tier", "tax", "transaction_id", "value", "item_list", "checkout_step", "checkout_option", "item_location_id"};
    public static jw6 g;
    public static jw6 h;
    public static jw6 i;
    public static jw6 j;

    public static final String A(String str, String str2, String str3, List list) {
        list.getClass();
        str3.getClass();
        StringBuilder sb = new StringBuilder(lra.p("uniform ", str, ";"));
        sb.append('\n');
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append("uniform " + ((String) it.next()) + ";");
            sb.append('\n');
        }
        sb.append('\n');
        sb.append(str2);
        sb.append("\n\n// x - y * floor(x / y), GLSL's mod: Metal's fmod keeps x's sign.\nfloat wrap(float x, float y) { return x - y * floor(x / y); }\n\n// Channel n (0 red, 8 green, 4 blue) of hsl(h, 0.85, 0.6): the prismatic F0 (SupporterMedal.prismArgb's).\nfloat hslc(float n, float h) {\n    float k = wrap(n + h * 12.0, 12.0);\n    return 0.6 - 0.34 * max(-1.0, min(min(k - 3.0, 9.0 - k), 1.0));\n}\n\nfloat3 hsl(float h) { return float3(hslc(0.0, h), hslc(8.0, h), hslc(4.0, h)); }\n\nfloat angle(float y, float x) { return atan(y, x); }\n\n");
        sb.append(str3);
        sb.append("\n\nhalf4 main(float2 p) { return face(p); }\n");
        return sb.toString();
    }

    public static final int B(int i2, float f2) {
        return (((int) (zsk.t(f2, 0.0f, 1.0f) * ((i2 >>> 24) & 255))) << 24) | (i2 & 16777215);
    }

    public static final void C(float f2, int i2, hod hodVar) {
        hodVar.getClass();
        hod.i(hodVar, i2, d0(i2), 1.6f, null, new gf(f2, (byte) 2), 24);
        hod.g(hodVar, I(i2), 0.0f, null, new gf(f2, (byte) 3), 6);
        mt0 mt0Var = hodVar.a;
        hod.i(hodVar, mt0Var.b, X(mt0Var), 1.3f, null, new m30(hodVar, f2, (byte) 0), 24);
        hod.g(hodVar, W(mt0Var), 0.0f, null, new gf(f2, (byte) 4), 6);
    }

    public static final void D(final float f2, float f3, int i2, int i3, hod hodVar) {
        k3b k3bVar;
        k3b k3bVar2;
        Float fValueOf = Float.valueOf(-1.2f);
        Float fValueOf2 = Float.valueOf(0.0f);
        hodVar.getClass();
        final float fD = i2 == 3 ? b3.d(f3, 0.3f, -1.6f, 2, 4) : 0.0f;
        int[] iArr = {-1, 1};
        for (int i4 = 0; i4 < 2; i4++) {
            final int i5 = iArr[i4];
            final float f4 = 50.0f + (i5 * 11.5f);
            if (i2 != 5) {
                if (i2 == 7) {
                    k3bVar = new k3b(Float.valueOf(-1.6f), Float.valueOf(1.2f));
                } else if (i2 != 8) {
                    k3bVar = new k3b(fValueOf2, fValueOf2);
                } else {
                    k3bVar2 = new k3b(Float.valueOf(2.4f), fValueOf);
                    k3bVar = k3bVar2;
                }
            } else if (i5 == 1) {
                k3bVar2 = new k3b(fValueOf, Float.valueOf(-0.6f));
                k3bVar = k3bVar2;
            } else {
                k3bVar = new k3b(fValueOf2, fValueOf2);
            }
            final float fFloatValue = ((Number) k3bVar.q).floatValue();
            final float fFloatValue2 = ((Number) k3bVar.t).floatValue();
            hod.g(hodVar, i3, 0.0f, null, new gt5() { // from class: t30
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    god godVar = (god) obj;
                    godVar.getClass();
                    float f5 = i5;
                    float f6 = f4;
                    float f7 = f6 - (5.0f * f5);
                    float f8 = f2;
                    float f9 = fFloatValue;
                    float f10 = f8 + f9;
                    float f11 = fD;
                    godVar.e(f7, f10 + f11);
                    float f12 = fFloatValue2;
                    float f13 = (f9 + f12) / 2.0f;
                    godVar.h(f6, (f8 - 1.8f) + f13 + f11, (f5 * 5.4f) + f6, f12 + f8 + f11);
                    godVar.h(f6, (f8 - 0.8f) + f13 + f11, f7, f10 + 0.9f + f11);
                    godVar.m();
                    return woi.a;
                }
            }, 6);
        }
    }

    public static final void E(float f2, float f3, float f4, int i2, int i3, hod hodVar) {
        byte b2;
        int i4;
        float f5;
        int i5;
        byte b3;
        float f6;
        float f7;
        hod hodVar2 = hodVar;
        hodVar2.getClass();
        float f8 = 1.0f;
        float fU = 1.0f - (k2g.u(f3) * 0.94f);
        int i6 = -1;
        byte b4 = 1;
        int[] iArr = {-1, 1};
        byte b5 = 0;
        int i7 = 0;
        while (true) {
            byte b6 = 2;
            if (i7 >= 2) {
                return;
            }
            int i8 = iArr[i7];
            float f9 = 50.0f + (i8 * 11.5f);
            if (i2 == b4 || i2 == 9 || (i2 == 2 && i8 == b4)) {
                b2 = b4;
                i4 = i7;
                f5 = f8;
                i5 = i6;
                b3 = b5;
                hod.x(hodVar, -14412257, 1.9f, 0.0f, null, new n30(f9, f2, b3), 12);
            } else {
                if (i2 != 4) {
                    f6 = (i2 == 5 || i2 == 8) ? 0.62f : f8;
                } else {
                    f6 = 0.45f;
                }
                if (i2 != 3) {
                    f7 = i2 != 6 ? f8 : 1.06f;
                } else {
                    f7 = 1.1f;
                }
                hodVar2.r();
                hodVar2.s(f8, f6 * fU, f9, (6.0f * f7) + f2);
                float f10 = f7;
                hod.g(hodVar2, -1, 0.0f, null, new o30(f9, i8, f10, f2, (byte) 0), 6);
                float f11 = f9 + (1.3f * f4);
                int iF0 = f0(0.62f, i3, -15594978);
                int iF1 = f0(0.5f, i3, i6);
                p30 p30Var = new p30(f11, f2, f10, b5);
                byte b7 = b5;
                i4 = i7;
                byte b8 = b4;
                hod.i(hodVar, i3, iF0, 0.8f, null, p30Var, 24);
                b2 = b8;
                hod.g(hodVar, iF0, 0.0f, null, new p30(f11, f10, f2, b8), 6);
                i5 = i6;
                f5 = 1.0f;
                hod.e(hodVar, f11, (f10 * 1.6f) + f2, 2.0f * f10, f10 * 3.0f, f0(0.85f, i3, -16120304), 0.0f, null, 96);
                hod.g(hodVar, iF1, 0.85f, null, new p30(f11, f10, f2, b6), 4);
                if (i2 == 6) {
                    hod.v(hodVar, f11 - 0.6f, f2 + 0.4f, b3.d(f3, 0.25f, 0.85f, 3, 4) * 2.6f, -1, 0.0f, null, 240);
                } else {
                    hodVar.r();
                    float f12 = f11 - 1.6f;
                    float f13 = f2 - 1.6f;
                    hodVar.n(-25.0f, f12, f13);
                    hod.e(hodVar, f12, f13, 1.8f, 1.2f, -1, 0.0f, null, 96);
                    hodVar.m();
                    hod.b(hodVar, f11 + 1.8f, f2 + 3.4f, 0.75f, -1, 0.0f, null, 48);
                }
                b3 = b7;
                hod.g(hodVar, -14412257, 0.0f, null, new o30(f9, i8, f10, f2, (byte) 1), 6);
                hod.x(hodVar, -14412257, 0.8f, 0.75f, null, new o30(f9, i8, f2, f10, (byte) 2), 8);
                hodVar.m();
            }
            i7 = i4 + 1;
            hodVar2 = hodVar;
            b5 = b3;
            f8 = f5;
            b4 = b2;
            i6 = i5;
        }
    }

    public static void F(hod hodVar, float f2, int i2, float f3, int i3, int i4, boolean z, boolean z2, gt5 gt5Var, int i5) {
        int i6;
        hod hodVar2 = hodVar;
        if ((i5 & 16) != 0) {
            mt0 mt0Var = hodVar2.a;
            i6 = -14412257;
        } else {
            i6 = i4;
        }
        mt0 mt0Var2 = hodVar2.a;
        byte b2 = 1;
        boolean z3 = (i5 & 64) != 0 ? true : z;
        boolean z4 = (i5 & 128) != 0 ? true : z2;
        gt5 mhVar = (i5 & 256) != 0 ? new mh((byte) 29) : gt5Var;
        hodVar2.getClass();
        mt0 mt0Var3 = hodVar2.a;
        float fH = k2g.H(f3);
        float f4 = f2 + 4.0f;
        if (z4 && i2 != 7 && i2 != 8) {
            int[] iArr = {-1, 1};
            for (int i7 = 0; i7 < 2; i7++) {
                float f5 = (iArr[i7] * 15.5f) + 50.0f;
                hod.e(hodVar2, f5, 12.5f + f2, 4.6f, 2.4f, -33123, 0.45f, null, 64);
                hodVar2 = hodVar;
                hod.x(hodVar2, f0(0.4f, -33123, -1750963), 0.7f, 0.8f, null, new n30(f5, f2, b2), 8);
            }
        }
        E(f4, f3, fH, i2, i3, hodVar);
        mhVar.j(hodVar);
        D(f2 - 5.0f, f3, i2, i6, hodVar);
        float f6 = fH * 0.5f;
        hodVar.k(f6 + 52.0f, 10.8f + f2, f6 + 51.0f, 12.0f + f2, 0.9f, 0.8f, X(mt0Var3));
        if (z3) {
            u6e.d0((fH * 0.6f) + 50.0f, 16.5f + f2, 3.2f, f3, i2, X(mt0Var3), hodVar);
        }
    }

    public static void G(hod hodVar, float[] fArr, int i2, float f2, int i3) {
        if ((i3 & 4) != 0) {
            f2 = 1.2f;
        }
        hod.i(hodVar, i2, (i3 & 8) != 0 ? d0(i2) : -12959648, 1.6f, null, new q30(fArr.length / 2, fArr, f2), 24);
    }

    public static final void H(hod hodVar, float f2) {
        hodVar.getClass();
        mt0 mt0Var = hodVar.a;
        byte b2 = 1;
        int[] iArr = {-1, 1};
        byte b3 = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            int i3 = iArr[i2];
            hod.i(hodVar, mt0Var.b, X(mt0Var), 1.2f, null, new r30(i3, f2, b3), 24);
            hod.g(hodVar, W(mt0Var), 0.0f, null, new r30(i3, f2, b2), 6);
        }
        gf gfVar = new gf(f2, (byte) 5);
        hod.g(hodVar, mt0Var.b, 0.0f, null, gfVar, 6);
        hod.g(hodVar, W(mt0Var), 0.0f, null, new gf(f2, (byte) 6), 6);
        hod.x(hodVar, X(mt0Var), 1.5f, 0.0f, null, gfVar, 12);
    }

    public static final int I(int i2) {
        return f0(0.28f, i2, -12967856);
    }

    public static long J(int i2, boolean z) {
        return (((long) i2) << 32) | (z ? 1L : 0L);
    }

    public static final String K(int i2) {
        return bjb.C(i2, "appWidget-");
    }

    public static final void L(ph4 ph4Var, xo1 xo1Var, xo1 xo1Var2) {
        if (xo1Var != null) {
            ph4.U0(ph4Var, xo1Var, 0L, 0L, 0.0f, null, 6, 62);
        }
        if (xo1Var2 != null) {
            ph4.U0(ph4Var, xo1Var2, 0L, 0L, 0.0f, null, 6, 62);
        }
    }

    public static final void M(q1a q1aVar, my1 my1Var, xo1 xo1Var, float f2, wie wieVar, j0h j0hVar, qh4 qh4Var) {
        my1Var.j();
        ArrayList arrayList = q1aVar.h;
        if (arrayList.size() <= 1 || (xo1Var instanceof h1g)) {
            N(q1aVar, my1Var, xo1Var, f2, wieVar, j0hVar, qh4Var);
        } else {
            if (!(xo1Var instanceof pie)) {
                qp3.c();
                return;
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float f3 = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                zv zvVar = ((o3b) arrayList.get(i2)).a;
                f3 += zvVar.f;
                fMax = Math.max(fMax, zvVar.h());
            }
            Shader shaderB = ((pie) xo1Var).b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                zv zvVar2 = ((o3b) arrayList.get(i3)).a;
                zvVar2.k(my1Var, new yo1(shaderB), f2, wieVar, j0hVar, qh4Var);
                my1Var.p(0.0f, zvVar2.f);
                matrix.setTranslate(0.0f, -zvVar2.f);
                shaderB.setLocalMatrix(matrix);
            }
        }
        my1Var.q();
    }

    public static final void N(q1a q1aVar, my1 my1Var, xo1 xo1Var, float f2, wie wieVar, j0h j0hVar, qh4 qh4Var) {
        ArrayList arrayList = q1aVar.h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            o3b o3bVar = (o3b) arrayList.get(i2);
            o3bVar.a.k(my1Var, xo1Var, f2, wieVar, j0hVar, qh4Var);
            my1Var.p(0.0f, o3bVar.a.f);
        }
    }

    public static void O(ph4 ph4Var, final b86 b86Var, p86 p86Var, long j2, long j3, fv7 fv7Var, xo1 xo1Var, x85 x85Var, int i2) {
        c96 c96Var = p86Var.t;
        long j4 = (i2 & 4) != 0 ? 0L : j2;
        long jI = (i2 & 8) != 0 ? ph4Var.i() : j3;
        final fv7 fv7Var2 = (i2 & 16) != 0 ? null : fv7Var;
        final xo1 xo1Var2 = (i2 & 32) != 0 ? null : xo1Var;
        x85 x85Var2 = (i2 & 64) == 0 ? x85Var : null;
        b86Var.getClass();
        final byte b2 = 0;
        final byte b3 = 1;
        boolean z = (fv7Var2 == null && xo1Var2 == null) ? false : true;
        if (!z && x85Var2 != null) {
            x85Var2.c();
        }
        if (!(b86Var instanceof ubh)) {
            if (!(b86Var instanceof wbh)) {
                qp3.c();
                return;
            }
            if (!z) {
                ph4.H0(ph4Var, ((wbh) b86Var).a, 0L, jI, 0.0f, null, 3, 58);
                return;
            }
            if (x85Var2 == null) {
                ds.r("Required value was null.");
                return;
            }
            j56 j56VarA = x85Var2.a(rn3.Q(c96Var), 0L);
            j56VarA.j(1);
            ph4Var.A(d26.O(ph4Var.i()), new gt5() { // from class: jk1
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    xo1 xo1Var3 = fv7Var2;
                    xo1 xo1Var4 = xo1Var2;
                    b86 b86Var2 = b86Var;
                    switch (b4) {
                        case 0:
                            ph4 ph4Var2 = (ph4) obj;
                            ph4Var2.getClass();
                            ph4.U0(ph4Var2, ((ubh) b86Var2).a, 0L, 0L, 0.0f, null, 3, 62);
                            dbg.L(ph4Var2, xo1Var4, xo1Var3);
                            break;
                        default:
                            ph4 ph4Var3 = (ph4) obj;
                            ph4Var3.getClass();
                            ph4.H0(ph4Var3, ((wbh) b86Var2).a, 0L, 0L, 0.0f, null, 3, 62);
                            dbg.L(ph4Var3, xo1Var4, xo1Var3);
                            break;
                    }
                    return woiVar;
                }
            }, j56VarA);
            if (((((j4 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || rma.c(j4, 0L)) {
                qt.t(ph4Var, j56VarA);
                return;
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L));
            ((p26) ph4Var.E0().t).E(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                qt.t(ph4Var, j56VarA);
                return;
            } finally {
                ((p26) ph4Var.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
            }
        }
        if (!z) {
            if (((((j4 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || rma.c(j4, 0L)) {
                ph4.U0(ph4Var, ((ubh) b86Var).a, 0L, ph4Var.i(), 0.0f, null, 3, 58);
                return;
            }
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j4 >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j4 & 4294967295L));
            ((p26) ph4Var.E0().t).E(fIntBitsToFloat3, fIntBitsToFloat4);
            try {
                ph4.U0(ph4Var, ((ubh) b86Var).a, 0L, ph4Var.i(), 0.0f, null, 3, 58);
                return;
            } finally {
                ((p26) ph4Var.E0().t).E(-fIntBitsToFloat3, -fIntBitsToFloat4);
            }
        }
        if (x85Var2 == null) {
            ds.r("Required value was null.");
            return;
        }
        j56 j56VarA2 = x85Var2.a(rn3.Q(c96Var), 0L);
        j56VarA2.j(1);
        ph4Var.A(d26.O(ph4Var.i()), new gt5() { // from class: jk1
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b4 = b2;
                woi woiVar = woi.a;
                xo1 xo1Var3 = fv7Var2;
                xo1 xo1Var4 = xo1Var2;
                b86 b86Var2 = b86Var;
                switch (b4) {
                    case 0:
                        ph4 ph4Var2 = (ph4) obj;
                        ph4Var2.getClass();
                        ph4.U0(ph4Var2, ((ubh) b86Var2).a, 0L, 0L, 0.0f, null, 3, 62);
                        dbg.L(ph4Var2, xo1Var4, xo1Var3);
                        break;
                    default:
                        ph4 ph4Var3 = (ph4) obj;
                        ph4Var3.getClass();
                        ph4.H0(ph4Var3, ((wbh) b86Var2).a, 0L, 0L, 0.0f, null, 3, 62);
                        dbg.L(ph4Var3, xo1Var4, xo1Var3);
                        break;
                }
                return woiVar;
            }
        }, j56VarA2);
        if (((((j4 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || rma.c(j4, 0L)) {
            qt.t(ph4Var, j56VarA2);
            return;
        }
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j4 >> 32));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        ((p26) ph4Var.E0().t).E(fIntBitsToFloat5, fIntBitsToFloat6);
        try {
            qt.t(ph4Var, j56VarA2);
        } finally {
            ((p26) ph4Var.E0().t).E(-fIntBitsToFloat5, -fIntBitsToFloat6);
        }
    }

    public static boolean P(CharSequence charSequence, String str) {
        char c2;
        int length = charSequence.length();
        if (charSequence == str) {
            return true;
        }
        if (length == str.length()) {
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = charSequence.charAt(i2);
                char cCharAt2 = str.charAt(i2);
                if (cCharAt == cCharAt2 || ((c2 = (char) ((cCharAt | ' ') - 97)) < 26 && c2 == ((char) ((cCharAt2 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static u6e Q(int i2) {
        gh1 gh1Var = gh1.q;
        if (i2 == 12) {
            return gh1.n;
        }
        switch (i2) {
            case -3:
            case 2:
                return gh1Var;
            case -2:
                return gh1.j;
            case -1:
                return gh1.p;
            case 0:
                return gh1.o;
            case 1:
                return gh1.s;
            case 3:
                return gh1.g;
            case 4:
                return gh1.m;
            case 5:
                return gh1.h;
            case 6:
                return gh1.i;
            case 7:
                return gh1.k;
            case 8:
                return gh1.l;
            default:
                return gh1.r;
        }
    }

    public static final jw6 R() {
        jw6 jw6Var = g;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Filled.ArrowForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(12.0f, 4.0f, -1.41f, 1.41f);
        q6bVarJ.h(16.17f, 11.0f);
        q6bVarJ.f(4.0f);
        q6bVarJ.o(2.0f);
        q6bVarJ.g(12.17f);
        q6bVarJ.i(-5.58f, 5.59f);
        q6bVarJ.h(12.0f, 20.0f);
        q6bVarJ.i(8.0f, -8.0f);
        q6bVarJ.c();
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        g = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 S() {
        jw6 jw6Var = h;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.AutoAwesome", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(19.0f, 9.0f, 1.25f, -2.75f);
        q6bVarJ.h(23.0f, 5.0f);
        q6bVarJ.i(-2.75f, -1.25f);
        q6bVarJ.h(19.0f, 1.0f);
        q6bVarJ.i(-1.25f, 2.75f);
        q6bVarJ.h(15.0f, 5.0f);
        bvc.t(q6bVarJ, 2.75f, 1.25f, 19.0f, 9.0f);
        q6bVarJ.j(11.5f, 9.5f);
        q6bVarJ.h(9.0f, 4.0f);
        q6bVarJ.h(6.5f, 9.5f);
        q6bVarJ.h(1.0f, 12.0f);
        q6bVarJ.i(5.5f, 2.5f);
        q6bVarJ.h(9.0f, 20.0f);
        q6bVarJ.i(2.5f, -5.5f);
        q6bVarJ.h(17.0f, 12.0f);
        q6bVarJ.i(-5.5f, -2.5f);
        q6bVarJ.c();
        q6bVarJ.j(19.0f, 15.0f);
        q6bVarJ.i(-1.25f, 2.75f);
        q6bVarJ.h(15.0f, 19.0f);
        q6bVarJ.i(2.75f, 1.25f);
        q6bVarJ.h(19.0f, 23.0f);
        q6bVarJ.i(1.25f, -2.75f);
        q6bVarJ.h(23.0f, 19.0f);
        bvc.t(q6bVarJ, -2.75f, -1.25f, 19.0f, 15.0f);
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        h = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 T() {
        jw6 jw6Var = i;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Bookmarks", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(19.0f, 18.0f);
        q6bVar.i(2.0f, 1.0f);
        q6bVar.n(3.0f);
        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVar.f(8.99f);
        q6bVar.d(7.89f, 1.0f, 7.0f, 1.9f, 7.0f, 3.0f);
        q6bVar.g(10.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        q6bVar.o(13.0f);
        q6bVar.c();
        q6bVar.j(15.0f, 5.0f);
        q6bVar.f(5.0f);
        q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVar.o(16.0f);
        q6bVar.i(7.0f, -3.0f);
        q6bVar.i(7.0f, 3.0f);
        q6bVar.n(7.0f);
        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        i = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 U() {
        jw6 jw6Var = j;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.CalendarMonth", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(19.0f, 4.0f);
        q6bVar.g(-1.0f);
        q6bVar.n(2.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(2.0f);
        q6bVar.f(8.0f);
        q6bVar.n(2.0f);
        q6bVar.f(6.0f);
        q6bVar.o(2.0f);
        q6bVar.f(5.0f);
        q6bVar.d(3.89f, 4.0f, 3.01f, 4.9f, 3.01f, 6.0f);
        q6bVar.h(3.0f, 20.0f);
        q6bVar.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(14.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.n(6.0f);
        q6bVar.d(21.0f, 4.9f, 20.1f, 4.0f, 19.0f, 4.0f);
        q6bVar.c();
        q6bVar.j(19.0f, 20.0f);
        q6bVar.f(5.0f);
        q6bVar.n(10.0f);
        q6bVar.g(14.0f);
        q6bVar.n(20.0f);
        q6bVar.c();
        q6bVar.j(9.0f, 14.0f);
        q6bVar.f(7.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(14.0f);
        q6bVar.c();
        cg5.B(q6bVar, 13.0f, 14.0f, -2.0f, -2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(14.0f);
        q6bVar.c();
        q6bVar.j(17.0f, 14.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(14.0f);
        q6bVar.c();
        q6bVar.j(9.0f, 18.0f);
        q6bVar.f(7.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(18.0f);
        q6bVar.c();
        q6bVar.j(13.0f, 18.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(18.0f);
        q6bVar.c();
        cg5.B(q6bVar, 17.0f, 18.0f, -2.0f, -2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(18.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        j = jw6VarB;
        return jw6VarB;
    }

    public static q4 V() {
        q4 q4Var = q4.g;
        if (q4Var != null) {
            return q4Var;
        }
        q4 q4Var2 = new q4((byte) 2);
        q4.g = q4Var2;
        return q4Var2;
    }

    public static final int W(mt0 mt0Var) {
        mt0Var.getClass();
        return f0(0.24f, mt0Var.b, -6274978);
    }

    public static final int X(mt0 mt0Var) {
        mt0Var.getClass();
        return f0(0.72f, mt0Var.b, -11919834);
    }

    public static final int Y(long j2) {
        return (int) (j2 >> 32);
    }

    public static final void Z(final float f2, final float f3, final float f4, final float f5, final float f6, float f7, int i2, final int i3, hod hodVar) {
        hodVar.getClass();
        hod.g(hodVar, i2, f7, null, new gt5() { // from class: s30
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                god godVar = (god) obj;
                godVar.getClass();
                int i4 = i3 << 1;
                float f8 = f5;
                float f9 = f6;
                float f10 = f4;
                float f11 = f2;
                float f12 = f3;
                if (i4 >= 0) {
                    int i5 = 0;
                    while (true) {
                        float f13 = (((((f9 - f8) * i5) / i4) + f8) * 3.1415927f) / 180.0f;
                        float f14 = i5 % 2 == 0 ? 1.4f + f10 : f10 - 1.6f;
                        double d2 = f13;
                        float fCos = (((float) Math.cos(d2)) * f14) + f11;
                        float fSin = (((float) Math.sin(d2)) * f14) + f12;
                        if (i5 == 0) {
                            godVar.e(fCos, fSin);
                        } else {
                            godVar.d(fCos, fSin);
                        }
                        if (i5 == i4) {
                            break;
                        }
                        i5++;
                    }
                }
                for (int i6 = i4; -1 < i6; i6--) {
                    double d3 = (((((f9 - f8) * i6) / i4) + f8) * 3.1415927f) / 180.0f;
                    float f15 = 2.6f + f10;
                    godVar.d((((float) Math.cos(d3)) * f15) + f11, (((float) Math.sin(d3)) * f15) + f12);
                }
                godVar.m();
                return woi.a;
            }
        }, 4);
    }

    public static final void a(int i2, et5 et5Var, uu5 uu5Var, jw6 jw6Var, String str, String str2, boolean z) {
        uu5 uu5Var2 = uu5Var;
        jw6Var.getClass();
        str.getClass();
        str2.getClass();
        et5Var.getClass();
        uu5Var2.k0(767985865);
        int i3 = i2 | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.g(str2) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024) | (uu5Var2.h(z) ? 16384 : 8192);
        if (uu5Var2.Y(i3 & 1, (i3 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(h8e.k(ayc.q(ttf.f(pr9Var, 1.0f), z, null, null, et5Var, 14), z ? 1.0f : 0.5f), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6Var, null, ttf.p(pr9Var, 24.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, (i3 & 14) | 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var2, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, (i3 >> 3) & 14, 0, 131066);
            r4h.b(str2, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, (i3 >> 6) & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vk(jw6Var, str, str2, et5Var, z, i2);
        }
    }

    public static final int a0(int[] iArr) {
        int length = iArr.length;
        int i2 = -1;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 > i3) {
                i2 = i4;
                i3 = i5;
            }
        }
        return i2;
    }

    public static final void b(li liVar, et5 et5Var, uu5 uu5Var, int i2) {
        Object xhVar;
        liVar.getClass();
        et5Var.getClass();
        uu5Var.k0(2140532836);
        byte b2 = 2;
        int i3 = (uu5Var.i(liVar) ? 4 : 2) | i2 | (uu5Var.i(et5Var) ? 32 : 16);
        byte b3 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            e4a e4aVarB = zsk.B(liVar.i, uu5Var);
            Object obj = (Context) uu5Var.k(st.b);
            Boolean boolValueOf = Boolean.valueOf(((ei) e4aVarB.getValue()).k);
            boolean zG = uu5Var.g(e4aVarB) | ((i3 & 112) == 32);
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (zG || objT == obj2) {
                objT = new p6(b3, null, et5Var, e4aVarB);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, boolValueOf);
            Object objD0 = ual.d0(R.string.error_failed_add_to_list, uu5Var);
            Boolean boolValueOf2 = Boolean.valueOf(((ei) e4aVarB.getValue()).j);
            boolean zG2 = uu5Var.g(e4aVarB) | uu5Var.i(obj) | uu5Var.g(objD0) | uu5Var.i(liVar);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj2) {
                xhVar = new xh(obj, objD0, liVar, e4aVarB, null, (byte) 0);
                uu5Var.t0(xhVar);
            } else {
                xhVar = objT2;
            }
            jn4.h((ut5) xhVar, uu5Var, boolValueOf2);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            ea6 ea6VarQ = n86.q(uu5Var);
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            p7b.s(null, ul8.N(285521952, new ob(ea6VarQ, do7VarA, zBooleanValue, e4aVarB, et5Var), uu5Var), ul8.N(-20112577, new c6(e4aVarB, (Object) r3, b2), uu5Var), null, null, 0, ((pl8) uu5Var.k(sl8.a)).a.n, 0L, null, ul8.N(-300921419, new vh((Object) ea6VarQ, (Object) e4aVarB, (Object) liVar, (Object) do7VarA, (byte) 0), uu5Var), uu5Var, 805306800, 441);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c6((Object) liVar, et5Var, i2, (byte) 3);
        }
    }

    public static final boolean b0(hc0 hc0Var) {
        int i2 = hc0Var.a;
        return Integer.MIN_VALUE <= i2 && i2 < -1;
    }

    public static final void c(final hw0 hw0Var, final boolean z, final boolean z2, final boolean z3, final boolean z4, final gt5 gt5Var, final gt5 gt5Var2, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final cz2 cz2Var, uu5 uu5Var, final int i2) {
        int i3;
        hw0Var.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-459684983);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.i(hw0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.h(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var.h(z4) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= uu5Var.i(gt5Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= uu5Var.i(et5Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= uu5Var.i(et5Var2) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= uu5Var.i(et5Var3) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if (uu5Var.Y(i4 & 1, (306783379 & i4) != 306783378)) {
            final String strN = e77.n(hw0Var.a, uu5Var);
            u6e.s(hw0Var.a, rpe.T(strN, hw0Var.b ? c6e.V(hw0Var.h) : null, uu5Var, 0), et5Var2, ul8.N(-2139038864, new bz0(hw0Var), uu5Var), ul8.N(-653482817, new vt5() { // from class: cz0
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((do2) obj).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), xe8.G, uu5Var2, 6);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                        u03.d.getClass();
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(ci7.l0);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(akd.y, uu5Var2, bo2VarA);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        hw0 hw0Var2 = hw0Var;
                        dbg.q(hw0Var2, uu5Var2, 0);
                        if (hw0Var2.l > 0) {
                            uu5Var2.i0(578654181);
                            dbg.p(hw0Var2.l, et5Var3, uu5Var2, 0);
                        } else {
                            uu5Var2.i0(758468089);
                        }
                        uu5Var2.r(false);
                        boolean zB = hw0Var2.b();
                        boolean z5 = z;
                        boolean z6 = z2;
                        if (zB) {
                            uu5Var2.i0(758516170);
                            dbg.t(strN, z5, z6, z3, z4, gt5Var, gt5Var2, uu5Var2, 0);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(758684345);
                            uu5Var2.r(false);
                        }
                        cz2Var.p(uu5Var2, 0);
                        ayc.k(uu5Var2, ttf.h(pr9Var, 4.0f));
                        boolean z7 = (z5 && z6) ? false : true;
                        sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 50.0f);
                        z3g z3gVar = new z3g(13.0f, 13.0f, 13.0f, 13.0f);
                        s1b s1bVar = qr1.a;
                        rpe.u(et5Var, sr9VarH, z7, z3gVar, qr1.j(0L, ((pl8) uu5Var2.k(sl8.a)).a.w, 0L, 0L, uu5Var2, 13), null, null, null, lyb.e, uu5Var2, 805306416, 480);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, ((i4 >> 18) & 896) | 27648);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: dz0
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    dbg.c(hw0Var, z, z2, z3, z4, gt5Var, gt5Var2, et5Var, et5Var2, et5Var3, cz2Var, (uu5) obj, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final boolean c0(long j2) {
        return (j2 & 1) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r2v39 */
    public static final void d(kie kieVar, et5 et5Var, boolean z, b41 b41Var, uu5 uu5Var, int i2) {
        final kie kieVar2;
        b41 b41Var2;
        uu5 uu5Var2;
        uu5 uu5Var3;
        int i3;
        b41 b41Var3;
        final ?? r2;
        uu5 uu5Var4 = uu5Var;
        kieVar.getClass();
        et5Var.getClass();
        uu5Var4.k0(337318258);
        final byte b2 = 2;
        int i4 = i2 | (uu5Var4.i(kieVar) ? 4 : 2) | (uu5Var4.i(et5Var) ? 32 : 16) | (uu5Var4.h(z) ? 256 : 128) | 1024;
        final byte b3 = 1;
        byte b4 = 0;
        if (uu5Var4.Y(i4 & 1, (i4 & 1171) != 1170)) {
            uu5Var4.d0();
            if ((i2 & 1) == 0 || uu5Var4.D()) {
                wzi wziVarA = zl9.a(uu5Var4);
                uu5Var3 = uu5Var;
                i3 = i4 & (-7169);
                b41Var3 = (b41) d26.R(r1d.a(b41.class), wziVarA, null, (szi) uu5Var4.k(zl9.a), v76.I(wziVarA), uu5Var);
            } else {
                uu5Var4.b0();
                i3 = i4 & (-7169);
                uu5Var3 = uu5Var4;
                b41Var3 = b41Var;
            }
            uu5Var3.s();
            Context context = (Context) uu5Var3.k(st.b);
            e4a e4aVarB = zsk.B(kieVar.i0, uu5Var3);
            Object[] objArr = new Object[0];
            boolean z2 = (i3 & 896) == 256;
            Object objT = uu5Var3.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                objT = new n31(b4, z);
                uu5Var3.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var3, 0);
            boolean zI = uu5Var3.i(kieVar);
            Object objT2 = uu5Var3.T();
            ja3 ja3Var = null;
            if (zI || objT2 == jy1Var) {
                objT2 = new y31(b4, ja3Var, kieVar);
                uu5Var3.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var3, woi.a);
            og ogVar = new og(b4);
            boolean zI2 = uu5Var3.i(kieVar);
            Object objT3 = uu5Var3.T();
            byte b5 = 3;
            if (zI2 || objT3 == jy1Var) {
                objT3 = new q31(kieVar, b5);
                uu5Var3.t0(objT3);
            }
            ti8 ti8VarA0 = qgl.a0(ogVar, (gt5) objT3, uu5Var3);
            Boolean boolValueOf = Boolean.valueOf(((lhe) e4aVarB.getValue()).g1);
            boolean zG = uu5Var3.g(e4aVarB) | uu5Var3.i(context);
            Object objT4 = uu5Var3.T();
            if (zG || objT4 == jy1Var) {
                objT4 = new z31(context, e4aVarB, ja3Var, b4);
                uu5Var3.t0(objT4);
            }
            jn4.h((ut5) objT4, uu5Var3, boolValueOf);
            Boolean boolValueOf2 = Boolean.valueOf(((lhe) e4aVarB.getValue()).h1);
            boolean zG2 = uu5Var3.g(e4aVarB) | uu5Var3.i(context);
            Object objT5 = uu5Var3.T();
            if (zG2 || objT5 == jy1Var) {
                objT5 = new z31(context, e4aVarB, ja3Var, b3);
                uu5Var3.t0(objT5);
            }
            jn4.h((ut5) objT5, uu5Var3, boolValueOf2);
            Boolean boolValueOf3 = Boolean.valueOf(((lhe) e4aVarB.getValue()).n1);
            boolean zG3 = uu5Var3.g(e4aVarB) | uu5Var3.i(context);
            Object objT6 = uu5Var3.T();
            if (zG3 || objT6 == jy1Var) {
                objT6 = new z31(context, e4aVarB, ja3Var, b2);
                uu5Var3.t0(objT6);
            }
            jn4.h((ut5) objT6, uu5Var3, boolValueOf3);
            lqd lqdVarA0 = bf3.a0(uu5Var3);
            final byte b6 = 3;
            b41 b41Var4 = b41Var3;
            kieVar2 = kieVar;
            uu5 uu5Var5 = uu5Var3;
            m26.b(n86.q(uu5Var3), lqdVarA0, ul8.N(504610660, new s9(((Boolean) uu5Var3.k(n86.a)).booleanValue(), (Object) et5Var, (Object) ti8VarA0, (Object) context, (byte) 5), uu5Var3), ttf.d(pr9.q, 1.0f), ul8.N(1494036222, new w31(lqdVarA0, e4aVar, kieVar, context, ti8VarA0, b41Var4, et5Var, e4aVarB), uu5Var3), uu5Var5, 28032);
            if (((lhe) e4aVarB.getValue()).k1 == null) {
                uu5Var5.i0(-1170379701);
                uu5Var5.r(false);
                r2 = 0;
            } else {
                uu5Var5.i0(-1170379700);
                boolean zI3 = uu5Var5.i(kieVar2);
                Object objT7 = uu5Var5.T();
                if (zI3 || objT7 == jy1Var) {
                    objT7 = new o31(kieVar2, (byte) 6);
                    uu5Var5.t0(objT7);
                }
                r2 = 0;
                cs4.t((et5) objT7, ul8.N(1099890863, new ut5() { // from class: p31
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b7 = b2;
                        woi woiVar = woi.a;
                        jy1 jy1Var2 = a13.a;
                        kie kieVar3 = kieVar2;
                        byte b8 = 2;
                        byte b9 = 1;
                        switch (b7) {
                            case 0:
                                uu5 uu5Var6 = (uu5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                if (!uu5Var6.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    uu5Var6.b0();
                                } else {
                                    boolean zI4 = uu5Var6.i(kieVar3);
                                    Object objT8 = uu5Var6.T();
                                    if (zI4 || objT8 == jy1Var2) {
                                        objT8 = new o31(kieVar3, (byte) 3);
                                        uu5Var6.t0(objT8);
                                    }
                                    rpe.y((et5) objT8, null, false, null, null, null, d77.q, uu5Var6, 805306368, 510);
                                }
                                break;
                            case 1:
                                uu5 uu5Var7 = (uu5) obj;
                                int iIntValue2 = ((Integer) obj2).intValue();
                                if (!uu5Var7.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uu5Var7.b0();
                                } else {
                                    boolean zI5 = uu5Var7.i(kieVar3);
                                    Object objT9 = uu5Var7.T();
                                    if (zI5 || objT9 == jy1Var2) {
                                        objT9 = new o31(kieVar3, b9);
                                        uu5Var7.t0(objT9);
                                    }
                                    rpe.y((et5) objT9, null, false, null, null, null, d77.r, uu5Var7, 805306368, 510);
                                }
                                break;
                            case 2:
                                uu5 uu5Var8 = (uu5) obj;
                                int iIntValue3 = ((Integer) obj2).intValue();
                                if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                    uu5Var8.b0();
                                } else {
                                    boolean zI6 = uu5Var8.i(kieVar3);
                                    Object objT10 = uu5Var8.T();
                                    if (zI6 || objT10 == jy1Var2) {
                                        objT10 = new o31(kieVar3, (byte) 5);
                                        uu5Var8.t0(objT10);
                                    }
                                    rpe.y((et5) objT10, null, false, null, null, null, d77.n, uu5Var8, 805306368, 510);
                                }
                                break;
                            default:
                                uu5 uu5Var9 = (uu5) obj;
                                int iIntValue4 = ((Integer) obj2).intValue();
                                if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                    uu5Var9.b0();
                                } else {
                                    boolean zI7 = uu5Var9.i(kieVar3);
                                    Object objT11 = uu5Var9.T();
                                    if (zI7 || objT11 == jy1Var2) {
                                        objT11 = new o31(kieVar3, b8);
                                        uu5Var9.t0(objT11);
                                    }
                                    rpe.y((et5) objT11, null, false, null, null, null, d77.o, uu5Var9, 805306368, 510);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var5), null, ul8.N(1452547377, new ut5() { // from class: p31
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b7 = b6;
                        woi woiVar = woi.a;
                        jy1 jy1Var2 = a13.a;
                        kie kieVar3 = kieVar2;
                        byte b8 = 2;
                        byte b9 = 1;
                        switch (b7) {
                            case 0:
                                uu5 uu5Var6 = (uu5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                if (!uu5Var6.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    uu5Var6.b0();
                                } else {
                                    boolean zI4 = uu5Var6.i(kieVar3);
                                    Object objT8 = uu5Var6.T();
                                    if (zI4 || objT8 == jy1Var2) {
                                        objT8 = new o31(kieVar3, (byte) 3);
                                        uu5Var6.t0(objT8);
                                    }
                                    rpe.y((et5) objT8, null, false, null, null, null, d77.q, uu5Var6, 805306368, 510);
                                }
                                break;
                            case 1:
                                uu5 uu5Var7 = (uu5) obj;
                                int iIntValue2 = ((Integer) obj2).intValue();
                                if (!uu5Var7.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uu5Var7.b0();
                                } else {
                                    boolean zI5 = uu5Var7.i(kieVar3);
                                    Object objT9 = uu5Var7.T();
                                    if (zI5 || objT9 == jy1Var2) {
                                        objT9 = new o31(kieVar3, b9);
                                        uu5Var7.t0(objT9);
                                    }
                                    rpe.y((et5) objT9, null, false, null, null, null, d77.r, uu5Var7, 805306368, 510);
                                }
                                break;
                            case 2:
                                uu5 uu5Var8 = (uu5) obj;
                                int iIntValue3 = ((Integer) obj2).intValue();
                                if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                    uu5Var8.b0();
                                } else {
                                    boolean zI6 = uu5Var8.i(kieVar3);
                                    Object objT10 = uu5Var8.T();
                                    if (zI6 || objT10 == jy1Var2) {
                                        objT10 = new o31(kieVar3, (byte) 5);
                                        uu5Var8.t0(objT10);
                                    }
                                    rpe.y((et5) objT10, null, false, null, null, null, d77.n, uu5Var8, 805306368, 510);
                                }
                                break;
                            default:
                                uu5 uu5Var9 = (uu5) obj;
                                int iIntValue4 = ((Integer) obj2).intValue();
                                if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                    uu5Var9.b0();
                                } else {
                                    boolean zI7 = uu5Var9.i(kieVar3);
                                    Object objT11 = uu5Var9.T();
                                    if (zI7 || objT11 == jy1Var2) {
                                        objT11 = new o31(kieVar3, b8);
                                        uu5Var9.t0(objT11);
                                    }
                                    rpe.y((et5) objT11, null, false, null, null, null, d77.o, uu5Var9, 805306368, 510);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var5), d77.p, ul8.N(1981532148, new x31(kieVar2, e4aVarB, b4), uu5Var5), null, null, uu5Var5, 1772592, 404);
                uu5Var5.r(false);
            }
            if (((lhe) e4aVarB.getValue()).l1 == null) {
                uu5Var5.i0(-1169210567);
                uu5Var5.r(r2);
            } else {
                uu5Var5.i0(-1169210566);
                boolean zI4 = uu5Var5.i(kieVar2);
                Object objT8 = uu5Var5.T();
                if (zI4 || objT8 == jy1Var) {
                    objT8 = new o31(kieVar2, r2);
                    uu5Var5.t0(objT8);
                }
                cs4.t((et5) objT8, ul8.N(-1827069018, new ut5() { // from class: p31
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b7 = r2;
                        woi woiVar = woi.a;
                        jy1 jy1Var2 = a13.a;
                        kie kieVar3 = kieVar2;
                        byte b8 = 2;
                        byte b9 = 1;
                        switch (b7) {
                            case 0:
                                uu5 uu5Var6 = (uu5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                if (!uu5Var6.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    uu5Var6.b0();
                                } else {
                                    boolean zI5 = uu5Var6.i(kieVar3);
                                    Object objT9 = uu5Var6.T();
                                    if (zI5 || objT9 == jy1Var2) {
                                        objT9 = new o31(kieVar3, (byte) 3);
                                        uu5Var6.t0(objT9);
                                    }
                                    rpe.y((et5) objT9, null, false, null, null, null, d77.q, uu5Var6, 805306368, 510);
                                }
                                break;
                            case 1:
                                uu5 uu5Var7 = (uu5) obj;
                                int iIntValue2 = ((Integer) obj2).intValue();
                                if (!uu5Var7.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uu5Var7.b0();
                                } else {
                                    boolean zI6 = uu5Var7.i(kieVar3);
                                    Object objT10 = uu5Var7.T();
                                    if (zI6 || objT10 == jy1Var2) {
                                        objT10 = new o31(kieVar3, b9);
                                        uu5Var7.t0(objT10);
                                    }
                                    rpe.y((et5) objT10, null, false, null, null, null, d77.r, uu5Var7, 805306368, 510);
                                }
                                break;
                            case 2:
                                uu5 uu5Var8 = (uu5) obj;
                                int iIntValue3 = ((Integer) obj2).intValue();
                                if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                    uu5Var8.b0();
                                } else {
                                    boolean zI7 = uu5Var8.i(kieVar3);
                                    Object objT11 = uu5Var8.T();
                                    if (zI7 || objT11 == jy1Var2) {
                                        objT11 = new o31(kieVar3, (byte) 5);
                                        uu5Var8.t0(objT11);
                                    }
                                    rpe.y((et5) objT11, null, false, null, null, null, d77.n, uu5Var8, 805306368, 510);
                                }
                                break;
                            default:
                                uu5 uu5Var9 = (uu5) obj;
                                int iIntValue4 = ((Integer) obj2).intValue();
                                if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                    uu5Var9.b0();
                                } else {
                                    boolean zI8 = uu5Var9.i(kieVar3);
                                    Object objT12 = uu5Var9.T();
                                    if (zI8 || objT12 == jy1Var2) {
                                        objT12 = new o31(kieVar3, b8);
                                        uu5Var9.t0(objT12);
                                    }
                                    rpe.y((et5) objT12, null, false, null, null, null, d77.o, uu5Var9, 805306368, 510);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var5), null, ul8.N(2068391848, new ut5() { // from class: p31
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b7 = b3;
                        woi woiVar = woi.a;
                        jy1 jy1Var2 = a13.a;
                        kie kieVar3 = kieVar2;
                        byte b8 = 2;
                        byte b9 = 1;
                        switch (b7) {
                            case 0:
                                uu5 uu5Var6 = (uu5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                if (!uu5Var6.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    uu5Var6.b0();
                                } else {
                                    boolean zI5 = uu5Var6.i(kieVar3);
                                    Object objT9 = uu5Var6.T();
                                    if (zI5 || objT9 == jy1Var2) {
                                        objT9 = new o31(kieVar3, (byte) 3);
                                        uu5Var6.t0(objT9);
                                    }
                                    rpe.y((et5) objT9, null, false, null, null, null, d77.q, uu5Var6, 805306368, 510);
                                }
                                break;
                            case 1:
                                uu5 uu5Var7 = (uu5) obj;
                                int iIntValue2 = ((Integer) obj2).intValue();
                                if (!uu5Var7.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uu5Var7.b0();
                                } else {
                                    boolean zI6 = uu5Var7.i(kieVar3);
                                    Object objT10 = uu5Var7.T();
                                    if (zI6 || objT10 == jy1Var2) {
                                        objT10 = new o31(kieVar3, b9);
                                        uu5Var7.t0(objT10);
                                    }
                                    rpe.y((et5) objT10, null, false, null, null, null, d77.r, uu5Var7, 805306368, 510);
                                }
                                break;
                            case 2:
                                uu5 uu5Var8 = (uu5) obj;
                                int iIntValue3 = ((Integer) obj2).intValue();
                                if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                    uu5Var8.b0();
                                } else {
                                    boolean zI7 = uu5Var8.i(kieVar3);
                                    Object objT11 = uu5Var8.T();
                                    if (zI7 || objT11 == jy1Var2) {
                                        objT11 = new o31(kieVar3, (byte) 5);
                                        uu5Var8.t0(objT11);
                                    }
                                    rpe.y((et5) objT11, null, false, null, null, null, d77.n, uu5Var8, 805306368, 510);
                                }
                                break;
                            default:
                                uu5 uu5Var9 = (uu5) obj;
                                int iIntValue4 = ((Integer) obj2).intValue();
                                if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                    uu5Var9.b0();
                                } else {
                                    boolean zI8 = uu5Var9.i(kieVar3);
                                    Object objT12 = uu5Var9.T();
                                    if (zI8 || objT12 == jy1Var2) {
                                        objT12 = new o31(kieVar3, b8);
                                        uu5Var9.t0(objT12);
                                    }
                                    rpe.y((et5) objT12, null, false, null, null, null, d77.o, uu5Var9, 805306368, 510);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var5), d77.s, d77.t, null, null, uu5Var5, 1772592, 404);
                uu5Var5.r(r2);
            }
            b41Var2 = b41Var4;
            uu5Var2 = uu5Var5;
        } else {
            kieVar2 = kieVar;
            uu5Var4.b0();
            b41Var2 = b41Var;
            uu5Var2 = uu5Var4;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) kieVar2, (Object) et5Var, z, (Object) b41Var2, i2, (byte) 4);
        }
    }

    public static final int d0(int i2) {
        return f0(0.78f, i2, -14807016);
    }

    public static final void e(int i2, et5 et5Var, uu5 uu5Var, boolean z) {
        byte b2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-609946108);
        int i3 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16);
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ttf.f(pr9Var, 1.0f), 32.0f);
            bo2 bo2VarA = zn2.a(jn4.e, xe8.H, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            sr9 sr9VarH = b3.h(20.0f, 20.0f, 20.0f, 20.0f, ttf.p(pr9Var, 64.0f));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarH, wl2.c(0.05f, ((pl8) uu5Var2.k(zk4Var)).a.q), qt.e);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarW);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            rs6.a(gq4.V(), null, ttf.p(pr9Var, 30.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, 432, 0);
            b3.t(uu5Var2, true, pr9Var, 16.0f, uu5Var2);
            r4h.b(ual.d0(z ? R.string.settings_local_backup_load_error : R.string.settings_local_backup_empty, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            if (z) {
                bvc.p(8.0f, 901182700, uu5Var2, uu5Var2, pr9Var);
                rpe.y(et5Var, null, false, null, null, null, d77.u, uu5Var, ((i3 >> 3) & 14) | 805306368, 510);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(901313396);
                uu5Var2.r(false);
            }
            b2 = 1;
            uu5Var2.r(true);
        } else {
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o21(z, et5Var, i2, b2);
        }
    }

    public static final float e0(int i2) {
        return (((i2 & 255) / 255.0f) * 0.0722f) + ((((i2 >> 8) & 255) / 255.0f) * 0.7152f) + ((((i2 >> 16) & 255) / 255.0f) * 0.2126f);
    }

    public static final void f(y3h y3hVar, sr9 sr9Var, boolean z, uq3 uq3Var, t5h t5hVar, xd7 xd7Var, f2h f2hVar, c3a c3aVar, xo1 xo1Var, xq3 xq3Var, yua yuaVar, lqd lqdVar, uu5 uu5Var, int i2) {
        uu5Var.k0(469439921);
        int i3 = i2 | (uu5Var.g(y3hVar) ? 4 : 2) | (uu5Var.g(sr9Var) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(false) ? 2048 : 1024) | (uu5Var.g(uq3Var) ? 16384 : 8192) | (uu5Var.g(t5hVar) ? 131072 : 65536) | (uu5Var.g(xd7Var) ? 1048576 : 524288) | (uu5Var.g(null) ? 8388608 : 4194304) | (uu5Var.g(f2hVar) ? 67108864 : 33554432) | (uu5Var.i(null) ? 536870912 : 268435456);
        int i4 = (uu5Var.g(c3aVar) ? 4 : 2) | (uu5Var.g(xo1Var) ? 32 : 16) | (uu5Var.g(xq3Var) ? 256 : 128) | (uu5Var.g(yuaVar) ? 2048 : 1024) | (uu5Var.g(lqdVar) ? 16384 : 8192);
        if (uu5Var.Y(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 9363) == 9362) ? false : true)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            int i5 = (i4 & 14) | 384 | (i4 & 112);
            int i6 = i4 << 3;
            g(y3hVar, sr9Var, z, uq3Var, t5hVar, xd7Var, f2hVar, c3aVar, xo1Var, xq3Var, yuaVar, lqdVar, uu5Var, i3 & 2147483646, i5 | (i6 & 7168) | (57344 & i6) | (i6 & 458752));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bf1(y3hVar, sr9Var, z, uq3Var, t5hVar, xd7Var, f2hVar, c3aVar, xo1Var, xq3Var, yuaVar, lqdVar, i2);
        }
    }

    public static final int f0(float f2, int i2, int i3) {
        return (g0(i2, i3, f2, 16) << 16) | (-16777216) | (g0(i2, i3, f2, 8) << 8) | g0(i2, i3, f2, 0);
    }

    public static final void g(final y3h y3hVar, final sr9 sr9Var, final boolean z, final uq3 uq3Var, final t5h t5hVar, final xd7 xd7Var, final f2h f2hVar, final c3a c3aVar, final xo1 xo1Var, final xq3 xq3Var, final yua yuaVar, final lqd lqdVar, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        int i5;
        final boolean z2;
        uu5 uu5Var2;
        c3a c3aVar2;
        boolean z3;
        pd8 pd8Var;
        final egi egiVar;
        Object s3hVar;
        w04 w04Var;
        wph wphVar;
        hc3 hc3Var;
        final tjb tjbVar;
        final fi2 fi2Var;
        boolean z4;
        final s3h s3hVar2;
        boolean z5;
        boolean z6;
        dsa dsaVar;
        uu5Var.k0(965149429);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(y3hVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.h(false) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var.g(uq3Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= uu5Var.g(t5hVar) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= uu5Var.g(xd7Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= uu5Var.g(null) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= uu5Var.g(f2hVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= uu5Var.i(null) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (uu5Var.g(c3aVar) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= uu5Var.g(xo1Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= uu5Var.g(null) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= uu5Var.g(xq3Var) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= (32768 & i3) == 0 ? uu5Var.g(yuaVar) : uu5Var.i(yuaVar) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= uu5Var.g(lqdVar) ? 131072 : 65536;
        }
        int i6 = i5 | 1572864;
        if (uu5Var.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (599187 & i6) == 599186) ? false : true)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            w04 w04Var2 = (w04) uu5Var.k(x13.e);
            eh7 eh7Var = (eh7) uu5Var.k(x13.j);
            final boolean zI = e77.i(f2hVar, bgd.H);
            jy1 jy1Var = a13.a;
            if (c3aVar == null) {
                uu5Var.i0(-2038132442);
                Object objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = tb2.h(uu5Var);
                }
                c3aVar2 = (c3a) objT;
                uu5Var.r(false);
            } else {
                uu5Var.i0(-204294191);
                uu5Var.r(false);
                c3aVar2 = c3aVar;
            }
            dsa dsaVar2 = dsa.q;
            dsa dsaVar3 = zI ? dsa.t : dsaVar2;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = soe.a(0, 2, hp1.u);
                uu5Var.t0(objT2);
            }
            c4a c4aVar = (c4a) objT2;
            boolean z7 = ((i4 & 14) == 4) | ((i6 & 896) == 256) | ((i6 & 7168) == 2048);
            Object objT3 = uu5Var.T();
            if (z7 || objT3 == jy1Var) {
                bgd bgdVar = bgd.D;
                if (!zI) {
                    bgdVar = null;
                }
                egi egiVar2 = new egi(y3hVar, uq3Var, bgdVar, xq3Var);
                uu5Var.t0(egiVar2);
                objT3 = egiVar2;
            }
            egi egiVar3 = (egi) objT3;
            boolean zG = uu5Var.g(egiVar3);
            Object objT4 = uu5Var.T();
            if (zG || objT4 == jy1Var) {
                objT4 = new w4h();
                uu5Var.t0(objT4);
            }
            final w4h w4hVar = (w4h) objT4;
            Object objT5 = uu5Var.T();
            if (objT5 == jy1Var) {
                objT5 = jn4.B(uu5Var);
                uu5Var.t0(objT5);
            }
            hc3 hc3Var2 = (hc3) objT5;
            uu5Var.i0(-2036249781);
            pd8 pd8Var2 = t5hVar.a.l;
            if (pd8Var2 == null) {
                uu5Var.i0(-204230468);
                pd8 pd8Var3 = (pd8) uu5Var.k(x13.k);
                z3 = false;
                uu5Var.r(false);
                pd8Var = pd8Var3;
            } else {
                z3 = false;
                uu5Var.i0(-204231708);
                uu5Var.r(false);
                pd8Var = pd8Var2;
            }
            tjb tjbVarB = ckb.b(pd8Var, uu5Var);
            uu5Var.r(z3);
            Object objT6 = uu5Var.T();
            if (objT6 == jy1Var) {
                objT6 = new wph();
                uu5Var.t0(objT6);
            }
            wph wphVar2 = (wph) objT6;
            fi2 fi2Var2 = (fi2) uu5Var.k(x13.c);
            boolean zG2 = uu5Var.g(egiVar3);
            Object objT7 = uu5Var.T();
            if (zG2 || objT7 == jy1Var) {
                egiVar = egiVar3;
                uu5Var2 = uu5Var;
                w04Var = w04Var2;
                s3hVar = new s3h(egiVar, w4hVar, w04Var, z, wphVar2, hc3Var2, tjbVarB, fi2Var2);
                wphVar = wphVar2;
                hc3Var = hc3Var2;
                tjbVar = tjbVarB;
                fi2Var = fi2Var2;
                z4 = true;
                uu5Var2.t0(s3hVar);
            } else {
                tjbVar = tjbVarB;
                egiVar = egiVar3;
                uu5Var2 = uu5Var;
                hc3Var = hc3Var2;
                w04Var = w04Var2;
                wphVar = wphVar2;
                fi2Var = fi2Var2;
                s3hVar = objT7;
                z4 = true;
            }
            s3h s3hVar3 = (s3h) s3hVar;
            final l76 l76Var = (l76) uu5Var2.k(x13.h);
            boolean zG3 = uu5Var2.g(hc3Var) | uu5Var2.g((z5h) uu5Var2.k(x13.n));
            Object objT8 = uu5Var2.T();
            if (zG3 || objT8 == jy1Var) {
                objT8 = new ef1();
                uu5Var2.t0(objT8);
            }
            final ef1 ef1Var = (ef1) objT8;
            boolean zG4 = uu5Var2.g(egiVar) | ((57344 & i4) == 16384 ? z4 : false) | uu5Var2.i(s3hVar3) | uu5Var2.i(l76Var) | uu5Var2.i(fi2Var) | uu5Var2.g(ef1Var) | uu5Var2.g(w04Var) | ((i4 & 896) == 256 ? z4 : false) | ((i4 & 7168) == 2048 ? z4 : false) | ((i6 & 3670016) == 1048576 ? z4 : false);
            Object objT9 = uu5Var2.T();
            if (zG4 || objT9 == jy1Var) {
                final w04 w04Var3 = w04Var;
                s3hVar2 = s3hVar3;
                et5 et5Var = new et5(uq3Var, s3hVar2, l76Var, fi2Var, ef1Var, w04Var3, z) { // from class: cf1
                    public final /* synthetic */ uq3 t;
                    public final /* synthetic */ s3h u;
                    public final /* synthetic */ l76 v;
                    public final /* synthetic */ fi2 w;
                    public final /* synthetic */ w04 x;
                    public final /* synthetic */ boolean y;

                    {
                        this.x = w04Var3;
                        this.y = z;
                    }

                    @Override // defpackage.et5
                    public final Object b() {
                        i0h i0hVar;
                        p4g p4gVar;
                        this.q.b = this.t;
                        s3h s3hVar4 = this.u;
                        boolean z8 = this.y;
                        if (!z8 && (i0hVar = s3hVar4.d.a) != null && (p4gVar = i0hVar.M) != null) {
                            p4gVar.l(null);
                            i0hVar.M = null;
                        }
                        s3hVar4.j = this.v;
                        s3hVar4.g = this.w;
                        s3hVar4.c = this.x;
                        s3hVar4.i = z8;
                        return woi.a;
                    }
                };
                z5 = z;
                uu5Var2.t0(et5Var);
                objT9 = et5Var;
            } else {
                z5 = z;
                s3hVar2 = s3hVar3;
            }
            jn4.p((et5) objT9, uu5Var2);
            boolean zI2 = uu5Var2.i(s3hVar2);
            Object objT10 = uu5Var2.T();
            if (zI2 || objT10 == jy1Var) {
                objT10 = new df1(s3hVar2, (byte) 0);
                uu5Var2.t0(objT10);
            }
            jn4.c(s3hVar2, (gt5) objT10, uu5Var2);
            int i7 = xd7Var.c;
            boolean z8 = (i7 == 7 || i7 == 8) ? false : z4;
            final f3h f3hVar = (f3h) s3hVar2.q.getValue();
            boolean zH = uu5Var2.h(z8) | uu5Var2.i(r16);
            Object objT11 = uu5Var2.T();
            if (zH || objT11 == jy1Var) {
                objT11 = new se1(z8, r16, (byte) 0);
                uu5Var2.t0(objT11);
            }
            sr9 sr9VarN0 = u6e.n0(sr9Var, z5, z8, (et5) objT11);
            c3a c3aVar3 = c3aVar2;
            y0h y0hVar = new y0h(egiVar, w4hVar, s3hVar2, uq3Var, z5, xd7Var, zI, c3aVar3, c4aVar);
            final s3h s3hVar4 = s3hVar2;
            c3a c3aVar4 = c3aVar3;
            final egi egiVar4 = egiVar;
            sr9 sr9VarK = sr9VarN0.K(y0hVar);
            boolean z9 = (z && f3hVar == f3h.q) ? z4 : false;
            if (eh7Var == eh7.t) {
                dsa dsaVar4 = dsaVar3;
                z6 = dsaVar4 != dsaVar2 ? false : z4;
                dsaVar = dsaVar4;
            } else {
                lqdVar = lqdVar;
                c3aVar4 = c3aVar4;
                z6 = z4;
                dsaVar = dsaVar3;
            }
            sr9 sr9VarK2 = bv3.K(sr9VarK, lqdVar, dsaVar, z9, z6, c3aVar4);
            final dsa dsaVar5 = dsaVar;
            final c3a c3aVar5 = c3aVar4;
            gmb.a.getClass();
            sr9 sr9VarZ = z(aab.i0(sr9VarK2, nal.i), new nge((Object) s3hVar4, (Object) hc3Var, (byte) 29));
            boolean z10 = z4;
            wa9 wa9VarC = tn1.c(xe8.u, z10);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarZ);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            final wph wphVar3 = wphVar;
            z2 = z;
            cz1.x(s3hVar4, z2, ul8.N(-673241599, new ut5() { // from class: te1
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var3 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        x0h x0hVar = yuaVar;
                        if (x0hVar == null) {
                            x0hVar = g.y;
                        }
                        x0hVar.b(ul8.N(1969169726, new ve1(c3aVar5, f2hVar, t5hVar, w4hVar, zI, f3hVar, egiVar4, s3hVar4, xo1Var, z, lqdVar, dsaVar5, wphVar3, tjbVar, xd7Var), uu5Var3), uu5Var3, 6);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2), uu5Var2, 392 | ((i4 >> 3) & 112));
            uu5Var2.r(z10);
        } else {
            z2 = z;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ue1
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i2 | 1);
                    int iK2 = nal.K(i3);
                    dbg.g(y3hVar, sr9Var, z2, uq3Var, t5hVar, xd7Var, f2hVar, c3aVar, xo1Var, xq3Var, yuaVar, lqdVar, (uu5) obj, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final int g0(int i2, int i3, float f2, int i4) {
        int i5 = (i2 >> i4) & 255;
        return zsk.u((int) (((((i3 >> i4) & 255) - i5) * f2) + i5), 0, 255);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x015d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0167  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:124:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:126:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:134:0x01da  */
    /* JADX WARN: Code duplicated, block: B:136:0x01de  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:140:0x0203  */
    /* JADX WARN: Code duplicated, block: B:141:0x0208  */
    /* JADX WARN: Code duplicated, block: B:144:0x0211  */
    /* JADX WARN: Code duplicated, block: B:145:0x0214  */
    /* JADX WARN: Code duplicated, block: B:148:0x021d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0220  */
    /* JADX WARN: Code duplicated, block: B:153:0x022c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0280  */
    /* JADX WARN: Code duplicated, block: B:158:0x0292  */
    /* JADX WARN: Code duplicated, block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:79:0x0107  */
    /* JADX WARN: Code duplicated, block: B:81:0x0110  */
    /* JADX WARN: Code duplicated, block: B:83:0x0118  */
    /* JADX WARN: Code duplicated, block: B:87:0x0123  */
    /* JADX WARN: Code duplicated, block: B:90:0x0130  */
    /* JADX WARN: Code duplicated, block: B:91:0x0133  */
    /* JADX WARN: Code duplicated, block: B:93:0x0137  */
    /* JADX WARN: Code duplicated, block: B:95:0x013f  */
    public static final void h(final c4h c4hVar, final gt5 gt5Var, final sr9 sr9Var, boolean z, final t5h t5hVar, final xd7 xd7Var, final vd7 vd7Var, final boolean z2, int i2, int i3, vbd vbdVar, gt5 gt5Var2, c3a c3aVar, final h1g h1gVar, cz2 cz2Var, uu5 uu5Var, final int i4, final int i5, final int i6) {
        boolean z3;
        int i7;
        int i8;
        final int i9;
        int i10;
        int i11;
        final int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z4;
        final vbd vbdVar2;
        final gt5 gt5Var3;
        final c3a c3aVar2;
        final cz2 cz2Var2;
        final boolean z5;
        f0d f0dVarW;
        int i24;
        jy1 jy1Var;
        int i25;
        int i26;
        vbd vbdVar3;
        Object objT;
        gt5 gt5Var4;
        c3a c3aVar3;
        int i27;
        int i28;
        gt5 gt5Var5;
        int i29;
        vbd vbdVar4;
        c3a c3aVar4;
        boolean z6;
        cz2 cz2Var3;
        int i30;
        int i31;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objT2;
        uu5Var.k0(-971111025);
        int i32 = i4 | (uu5Var.g(c4hVar) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128);
        int i33 = i6 & 8;
        if (i33 != 0) {
            i7 = i32 | 3072;
            z3 = z;
        } else {
            z3 = z;
            i7 = i32 | (uu5Var.h(z3) ? 2048 : 1024);
        }
        if ((i6 & 16) != 0) {
            i8 = i7 | 24576;
        } else {
            i8 = i7 | (uu5Var.h(false) ? 16384 : 8192);
        }
        int i34 = i8 | (uu5Var.g(t5hVar) ? 131072 : 65536);
        if ((i4 & 1572864) == 0) {
            i34 |= uu5Var.g(xd7Var) ? 1048576 : 524288;
        }
        int i35 = 1024;
        int i36 = i34 | (uu5Var.g(vd7Var) ? 8388608 : 4194304);
        if ((i4 & 100663296) == 0) {
            i36 |= uu5Var.h(z2) ? 67108864 : 33554432;
        }
        if ((i6 & 512) == 0) {
            i9 = i2;
            int i37 = uu5Var.e(i9) ? 536870912 : 268435456;
            i10 = i36 | i37;
            i11 = i6 & 1024;
            if (i11 != 0) {
                i14 = i5 | 6;
                i12 = i3;
            } else {
                i12 = i3;
                if (uu5Var.e(i12)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i14 = i5 | i13;
            }
            i15 = i6 & 2048;
            if (i15 != 0) {
                i17 = i14 | 48;
            } else {
                if (uu5Var.g(vbdVar)) {
                    i16 = 32;
                } else {
                    i16 = 16;
                }
                i17 = i14 | i16;
            }
            i18 = i17;
            i19 = i18 | 384;
            i20 = i6 & 8192;
            if (i20 != 0) {
                i21 = i18 | 3456;
            } else {
                if (uu5Var.g(c3aVar)) {
                    i35 = 2048;
                }
                i21 = i19 | i35;
            }
            i22 = i21 | (uu5Var.g(h1gVar) ? 16384 : 8192);
            i23 = i6 & 32768;
            if (i23 != 0) {
                i22 |= 196608;
            } else if ((i5 & 196608) == 0) {
                i22 |= uu5Var.i(cz2Var) ? 131072 : 65536;
            }
            if ((i10 & 306783379) == 306783378 || (i22 & 74899) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i10 & 1, z4)) {
                uu5Var.d0();
                i24 = i4 & 1;
                jy1Var = a13.a;
                if (i24 != 0 || uu5Var.D()) {
                    if (i33 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 512) != 0) {
                        if (z2) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i26 = i10 & (-1879048193);
                    } else {
                        i25 = i9;
                        i26 = i10;
                    }
                    if (i11 != 0) {
                        i12 = 1;
                    }
                    if (i15 != 0) {
                        vbdVar3 = bgd.O;
                    } else {
                        vbdVar3 = vbdVar;
                    }
                    objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = new ta1((byte) 3);
                        uu5Var.t0(objT);
                    }
                    gt5Var4 = (gt5) objT;
                    if (i20 != 0) {
                        c3aVar3 = null;
                    } else {
                        c3aVar3 = c3aVar;
                    }
                    if (i23 != 0) {
                        i28 = i12;
                        i29 = i26;
                        c3aVar4 = c3aVar3;
                        z6 = z3;
                        cz2Var3 = ihk.f;
                        i27 = i25;
                        gt5Var5 = gt5Var4;
                        vbdVar4 = vbdVar3;
                    } else {
                        i27 = i25;
                        i28 = i12;
                        gt5Var5 = gt5Var4;
                        i29 = i26;
                        vbdVar4 = vbdVar3;
                        c3aVar4 = c3aVar3;
                        z6 = z3;
                        cz2Var3 = cz2Var;
                    }
                } else {
                    uu5Var.b0();
                    if ((i6 & 512) != 0) {
                        vbdVar4 = vbdVar;
                        i27 = i9;
                        i28 = i12;
                        z6 = z3;
                        c3aVar4 = c3aVar;
                        cz2Var3 = cz2Var;
                        i29 = i10 & (-1879048193);
                        gt5Var5 = gt5Var2;
                    } else {
                        vbdVar4 = vbdVar;
                        gt5Var5 = gt5Var2;
                        i27 = i9;
                        i28 = i12;
                        z6 = z3;
                        i29 = i10;
                        c3aVar4 = c3aVar;
                        cz2Var3 = cz2Var;
                    }
                }
                uu5Var.s();
                ww6 ww6VarB = xd7Var.b(z2);
                boolean z10 = !z2;
                c3a c3aVar5 = c3aVar4;
                if (z2) {
                    i30 = 1;
                    i31 = 1;
                } else {
                    i30 = i27;
                    i31 = i28;
                }
                if ((i29 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z11 = z7;
                if ((i29 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z11 | z8;
                objT2 = uu5Var.T();
                if (z9 || objT2 == jy1Var) {
                    objT2 = new z(c4hVar, gt5Var, (byte) 24);
                    uu5Var.t0(objT2);
                }
                int i38 = i22 << 9;
                yy1.k(c4hVar, (gt5) objT2, sr9Var, t5hVar, vbdVar4, gt5Var5, c3aVar5, h1gVar, z10, i30, i31, ww6VarB, vd7Var, z6, cz2Var3, uu5Var, (i29 & 910) | ((i29 >> 6) & 7168) | (i38 & 57344) | 196608 | (i38 & 3670016) | (i38 & 29360128), ((i29 >> 15) & 896) | (i29 & 7168) | (i29 & 57344) | (i22 & 458752));
                vbdVar2 = vbdVar4;
                gt5Var3 = gt5Var5;
                z5 = z6;
                cz2Var2 = cz2Var3;
                i9 = i27;
                i12 = i28;
                c3aVar2 = c3aVar5;
            } else {
                uu5Var.b0();
                vbdVar2 = vbdVar;
                gt5Var3 = gt5Var2;
                c3aVar2 = c3aVar;
                cz2Var2 = cz2Var;
                z5 = z3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ye1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i4 | 1);
                        int iK2 = nal.K(i5);
                        c4h c4hVar2 = c4hVar;
                        gt5 gt5Var6 = gt5Var;
                        sr9 sr9Var2 = sr9Var;
                        boolean z12 = z5;
                        t5h t5hVar2 = t5hVar;
                        xd7 xd7Var2 = xd7Var;
                        vd7 vd7Var2 = vd7Var;
                        boolean z13 = z2;
                        int i39 = i9;
                        boolean z14 = i12;
                        vbd vbdVar5 = vbdVar2;
                        gt5 gt5Var7 = gt5Var3;
                        c3a c3aVar6 = c3aVar2;
                        h1g h1gVar2 = h1gVar;
                        cz2 cz2Var4 = cz2Var2;
                        char c2 = i6;
                        dbg.h(c4hVar2, gt5Var6, sr9Var2, z12, t5hVar2, xd7Var2, vd7Var2, z13, i39, z14 ? 1 : 0, vbdVar5, gt5Var7, c3aVar6, h1gVar2, cz2Var4, (uu5) obj, iK, iK2, c2);
                        return woi.a;
                    }
                };
            }
        }
        i9 = i2;
        i10 = i36 | i37;
        i11 = i6 & 1024;
        if (i11 != 0) {
            i14 = i5 | 6;
            i12 = i3;
        } else {
            i12 = i3;
            if (uu5Var.e(i12)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i14 = i5 | i13;
        }
        i15 = i6 & 2048;
        if (i15 != 0) {
            i17 = i14 | 48;
        } else {
            if (uu5Var.g(vbdVar)) {
                i16 = 32;
            } else {
                i16 = 16;
            }
            i17 = i14 | i16;
        }
        i18 = i17;
        i19 = i18 | 384;
        i20 = i6 & 8192;
        if (i20 != 0) {
            i21 = i18 | 3456;
        } else {
            if (uu5Var.g(c3aVar)) {
                i35 = 2048;
            }
            i21 = i19 | i35;
        }
        i22 = i21 | (uu5Var.g(h1gVar) ? 16384 : 8192);
        i23 = i6 & 32768;
        if (i23 != 0) {
            i22 |= 196608;
        } else if ((i5 & 196608) == 0) {
            i22 |= uu5Var.i(cz2Var) ? 131072 : 65536;
        }
        if ((i10 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (uu5Var.Y(i10 & 1, z4)) {
            uu5Var.d0();
            i24 = i4 & 1;
            jy1Var = a13.a;
            if (i24 != 0) {
                if (i33 != 0) {
                    z3 = true;
                }
                if ((i6 & 512) != 0) {
                    if (z2) {
                        i25 = 1;
                    } else {
                        i25 = Integer.MAX_VALUE;
                    }
                    i26 = i10 & (-1879048193);
                } else {
                    i25 = i9;
                    i26 = i10;
                }
                if (i11 != 0) {
                    i12 = 1;
                }
                if (i15 != 0) {
                    vbdVar3 = bgd.O;
                } else {
                    vbdVar3 = vbdVar;
                }
                objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = new ta1((byte) 3);
                    uu5Var.t0(objT);
                }
                gt5Var4 = (gt5) objT;
                if (i20 != 0) {
                    c3aVar3 = null;
                } else {
                    c3aVar3 = c3aVar;
                }
                if (i23 != 0) {
                    i28 = i12;
                    i29 = i26;
                    c3aVar4 = c3aVar3;
                    z6 = z3;
                    cz2Var3 = ihk.f;
                    i27 = i25;
                    gt5Var5 = gt5Var4;
                    vbdVar4 = vbdVar3;
                } else {
                    i27 = i25;
                    i28 = i12;
                    gt5Var5 = gt5Var4;
                    i29 = i26;
                    vbdVar4 = vbdVar3;
                    c3aVar4 = c3aVar3;
                    z6 = z3;
                    cz2Var3 = cz2Var;
                }
            } else {
                if (i33 != 0) {
                    z3 = true;
                }
                if ((i6 & 512) != 0) {
                    if (z2) {
                        i25 = 1;
                    } else {
                        i25 = Integer.MAX_VALUE;
                    }
                    i26 = i10 & (-1879048193);
                } else {
                    i25 = i9;
                    i26 = i10;
                }
                if (i11 != 0) {
                    i12 = 1;
                }
                if (i15 != 0) {
                    vbdVar3 = bgd.O;
                } else {
                    vbdVar3 = vbdVar;
                }
                objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = new ta1((byte) 3);
                    uu5Var.t0(objT);
                }
                gt5Var4 = (gt5) objT;
                if (i20 != 0) {
                    c3aVar3 = null;
                } else {
                    c3aVar3 = c3aVar;
                }
                if (i23 != 0) {
                    i28 = i12;
                    i29 = i26;
                    c3aVar4 = c3aVar3;
                    z6 = z3;
                    cz2Var3 = ihk.f;
                    i27 = i25;
                    gt5Var5 = gt5Var4;
                    vbdVar4 = vbdVar3;
                } else {
                    i27 = i25;
                    i28 = i12;
                    gt5Var5 = gt5Var4;
                    i29 = i26;
                    vbdVar4 = vbdVar3;
                    c3aVar4 = c3aVar3;
                    z6 = z3;
                    cz2Var3 = cz2Var;
                }
            }
            uu5Var.s();
            ww6 ww6VarB2 = xd7Var.b(z2);
            boolean z12 = !z2;
            c3a c3aVar6 = c3aVar4;
            if (z2) {
                i30 = 1;
                i31 = 1;
            } else {
                i30 = i27;
                i31 = i28;
            }
            if ((i29 & 14) == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z13 = z7;
            if ((i29 & 112) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z13 | z8;
            objT2 = uu5Var.T();
            if (z9) {
                objT2 = new z(c4hVar, gt5Var, (byte) 24);
                uu5Var.t0(objT2);
            } else {
                objT2 = new z(c4hVar, gt5Var, (byte) 24);
                uu5Var.t0(objT2);
            }
            int i39 = i22 << 9;
            yy1.k(c4hVar, (gt5) objT2, sr9Var, t5hVar, vbdVar4, gt5Var5, c3aVar6, h1gVar, z12, i30, i31, ww6VarB2, vd7Var, z6, cz2Var3, uu5Var, (i29 & 910) | ((i29 >> 6) & 7168) | (i39 & 57344) | 196608 | (i39 & 3670016) | (i39 & 29360128), ((i29 >> 15) & 896) | (i29 & 7168) | (i29 & 57344) | (i22 & 458752));
            vbdVar2 = vbdVar4;
            gt5Var3 = gt5Var5;
            z5 = z6;
            cz2Var2 = cz2Var3;
            i9 = i27;
            i12 = i28;
            c3aVar2 = c3aVar6;
        } else {
            uu5Var.b0();
            vbdVar2 = vbdVar;
            gt5Var3 = gt5Var2;
            c3aVar2 = c3aVar;
            cz2Var2 = cz2Var;
            z5 = z3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ye1
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i4 | 1);
                    int iK2 = nal.K(i5);
                    c4h c4hVar2 = c4hVar;
                    gt5 gt5Var6 = gt5Var;
                    sr9 sr9Var2 = sr9Var;
                    boolean z14 = z5;
                    t5h t5hVar2 = t5hVar;
                    xd7 xd7Var2 = xd7Var;
                    vd7 vd7Var2 = vd7Var;
                    boolean z15 = z2;
                    int i310 = i9;
                    boolean z16 = i12;
                    vbd vbdVar5 = vbdVar2;
                    gt5 gt5Var7 = gt5Var3;
                    c3a c3aVar7 = c3aVar2;
                    h1g h1gVar2 = h1gVar;
                    cz2 cz2Var4 = cz2Var2;
                    char c2 = i6;
                    dbg.h(c4hVar2, gt5Var6, sr9Var2, z14, t5hVar2, xd7Var2, vd7Var2, z15, i310, z16 ? 1 : 0, vbdVar5, gt5Var7, c3aVar7, h1gVar2, cz2Var4, (uu5) obj, iK, iK2, c2);
                    return woi.a;
                }
            };
        }
    }

    public static final v2a h0(oe... oeVarArr) {
        ArrayList arrayList = new ArrayList(oeVarArr.length);
        for (oe oeVar : oeVarArr) {
            arrayList.add(new k3b(oeVar.a, oeVar.b));
        }
        k3b[] k3bVarArr = (k3b[]) arrayList.toArray(new k3b[0]);
        k3b[] k3bVarArr2 = (k3b[]) Arrays.copyOf(k3bVarArr, k3bVarArr.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(k3bVarArr2.length));
        jk8.Y(linkedHashMap, k3bVarArr2);
        return new v2a(linkedHashMap);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0123  */
    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:106:0x0135  */
    /* JADX WARN: Code duplicated, block: B:108:0x013c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0144  */
    /* JADX WARN: Code duplicated, block: B:111:0x0147  */
    /* JADX WARN: Code duplicated, block: B:115:0x0152  */
    /* JADX WARN: Code duplicated, block: B:121:0x0170  */
    /* JADX WARN: Code duplicated, block: B:124:0x017a  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:139:0x01bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:145:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:146:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:155:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:160:0x0206  */
    /* JADX WARN: Code duplicated, block: B:161:0x0218  */
    /* JADX WARN: Code duplicated, block: B:165:0x023e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0252  */
    /* JADX WARN: Code duplicated, block: B:169:0x0255  */
    /* JADX WARN: Code duplicated, block: B:173:0x025f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0272  */
    /* JADX WARN: Code duplicated, block: B:177:0x0277  */
    /* JADX WARN: Code duplicated, block: B:180:0x0285  */
    /* JADX WARN: Code duplicated, block: B:184:0x0291  */
    /* JADX WARN: Code duplicated, block: B:186:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:189:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:92:0x0107  */
    /* JADX WARN: Code duplicated, block: B:93:0x010a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    public static final void i(final String str, final gt5 gt5Var, final sr9 sr9Var, boolean z, final t5h t5hVar, final xd7 xd7Var, vd7 vd7Var, final boolean z2, int i2, int i3, vbd vbdVar, gt5 gt5Var2, c3a c3aVar, final h1g h1gVar, final cz2 cz2Var, uu5 uu5Var, final int i4, final int i5) {
        int i6;
        boolean z3;
        int i7;
        int i8;
        vd7 vd7Var2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z4;
        final int i25;
        final vbd vbdVar2;
        final c3a c3aVar2;
        final boolean z5;
        final int i26;
        final vd7 vd7Var3;
        final gt5 gt5Var3;
        f0d f0dVarW;
        int i27;
        Object obj;
        int i28;
        vbd vbdVar3;
        Object objT;
        c3a c3aVar3;
        c3a c3aVar4;
        int i29;
        boolean z6;
        int i30;
        Object objT2;
        e4a e4aVar;
        int i31;
        c4h c4hVar;
        boolean zG;
        Object objT3;
        boolean z7;
        Object objT4;
        e4a e4aVar2;
        int i32;
        boolean z8;
        Object objT5;
        int i33;
        int i34;
        int i35;
        uu5Var.k0(2026950908);
        if ((i4 & 6) == 0) {
            i6 = (uu5Var.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        int i36 = i5 & 8;
        if (i36 == 0) {
            if ((i4 & 3072) == 0) {
                z3 = z;
                i6 |= uu5Var.h(z3) ? 2048 : 1024;
            }
            if ((i5 & 16) != 0) {
                i6 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (uu5Var.h(false)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i6 |= i7;
            }
            if ((i4 & 196608) == 0) {
                if (uu5Var.g(t5hVar)) {
                    i35 = 131072;
                } else {
                    i35 = 65536;
                }
                i6 |= i35;
            }
            if ((i4 & 1572864) == 0) {
                if (uu5Var.g(xd7Var)) {
                    i34 = 1048576;
                } else {
                    i34 = 524288;
                }
                i6 |= i34;
            }
            i8 = i5 & 128;
            if (i8 != 0) {
                i6 |= 12582912;
                vd7Var2 = vd7Var;
            } else {
                vd7Var2 = vd7Var;
                if ((i4 & 12582912) == 0) {
                    if (uu5Var.g(vd7Var2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i6 |= i9;
                }
            }
            if ((i4 & 100663296) == 0) {
                if (uu5Var.h(z2)) {
                    i33 = 67108864;
                } else {
                    i33 = 33554432;
                }
                i6 |= i33;
            }
            if ((i4 & 805306368) == 0) {
                if ((i5 & 512) == 0) {
                    i10 = i2;
                    int i37 = uu5Var.e(i10) ? 536870912 : 268435456;
                    i6 |= i37;
                } else {
                    i10 = i2;
                }
                i6 |= i37;
            } else {
                i10 = i2;
            }
            i11 = i5 & 1024;
            if (i11 != 0) {
                i13 = 196614;
            } else {
                if (uu5Var.e(i3)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i13 = 196608 | i12;
            }
            i14 = i5 & 2048;
            if (i14 != 0) {
                i16 = i13 | 48;
            } else {
                if (uu5Var.g(vbdVar)) {
                    i15 = 32;
                } else {
                    i15 = 16;
                }
                i16 = i13 | i15;
            }
            i17 = i16;
            i18 = i6;
            i19 = i17 | 384;
            i20 = i5 & 8192;
            if (i20 != 0) {
                i22 = i17 | 3456;
            } else {
                if (uu5Var.g(c3aVar)) {
                    i21 = 2048;
                } else {
                    i21 = 1024;
                }
                i22 = i19 | i21;
            }
            i23 = i22 | (uu5Var.g(h1gVar) ? 16384 : 8192);
            i24 = 1;
            if ((i18 & 306783379) == 306783378 || (i23 & 74899) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i18 & 1, z4)) {
                uu5Var.d0();
                i27 = i4 & 1;
                obj = a13.a;
                if (i27 != 0 || uu5Var.D()) {
                    if (i36 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        vd7Var2 = vd7.e;
                    }
                    if ((i5 & 512) != 0) {
                        if (z2) {
                            i28 = 1;
                        } else {
                            i28 = Integer.MAX_VALUE;
                        }
                        i18 &= -1879048193;
                    } else {
                        i28 = i10;
                    }
                    if (i11 != 0) {
                        i3 = 1;
                    } else {
                        i3 = i3;
                    }
                    if (i14 != 0) {
                        vbdVar3 = bgd.O;
                    } else {
                        vbdVar3 = vbdVar;
                    }
                    objT = uu5Var.T();
                    if (objT == obj) {
                        objT = new ta1((byte) 4);
                        uu5Var.t0(objT);
                    }
                    gt5 gt5Var4 = (gt5) objT;
                    if (i20 != 0) {
                        c3aVar3 = null;
                    } else {
                        c3aVar3 = c3aVar;
                    }
                    vd7Var2 = vd7Var2;
                    c3aVar4 = c3aVar3;
                    gt5Var2 = gt5Var4;
                    vbdVar = vbdVar3;
                    i29 = i18;
                    z6 = false;
                } else {
                    uu5Var.b0();
                    if ((i5 & 512) != 0) {
                        int i38 = i10;
                        i29 = i18 & (-1879048193);
                        i28 = i38;
                    } else {
                        i28 = i10;
                        i29 = i18;
                    }
                    z6 = false;
                    c3aVar4 = c3aVar;
                }
                uu5Var.s();
                i30 = i28;
                objT2 = uu5Var.T();
                if (objT2 == obj) {
                    objT2 = tl8.B(new c4h(6, 0L, str));
                    uu5Var.t0(objT2);
                }
                e4aVar = (e4a) objT2;
                c4h c4hVar2 = (c4h) e4aVar.getValue();
                i31 = i3;
                c4hVar = new c4h(new b40(str), c4hVar2.b, c4hVar2.c);
                zG = uu5Var.g(c4hVar);
                objT3 = uu5Var.T();
                if (zG || objT3 == obj) {
                    objT3 = new e5(c4hVar, e4aVar, (byte) 25);
                    uu5Var.t0(objT3);
                }
                jn4.p((et5) objT3, uu5Var);
                if ((i29 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = z6;
                }
                objT4 = uu5Var.T();
                if (z7 || objT4 == obj) {
                    objT4 = tl8.B(str);
                    uu5Var.t0(objT4);
                }
                e4aVar2 = (e4a) objT4;
                ww6 ww6VarB = xd7Var.b(z2);
                boolean z9 = !z2;
                if (z2) {
                    i32 = 1;
                } else {
                    i32 = i30;
                    i24 = i31;
                }
                boolean zG2 = uu5Var.g(e4aVar2);
                if ((i29 & 112) == 32) {
                    z6 = true;
                }
                z8 = zG2 | z6;
                objT5 = uu5Var.T();
                if (z8 || objT5 == obj) {
                    objT5 = new ze1(gt5Var, e4aVar, e4aVar2);
                    uu5Var.t0(objT5);
                }
                int i39 = i23 << 9;
                boolean z10 = z3;
                yy1.k(c4hVar, (gt5) objT5, sr9Var, t5hVar, vbdVar, gt5Var2, c3aVar4, h1gVar, z9, i32, i24, ww6VarB, vd7Var2, z10, cz2Var, uu5Var, (i29 & 896) | ((i29 >> 6) & 7168) | (i39 & 57344) | 196608 | (3670016 & i39) | (i39 & 29360128), ((i29 >> 15) & 896) | (i29 & 7168) | (i29 & 57344) | 196608);
                i26 = i30;
                i25 = i31;
                vbdVar2 = vbdVar;
                gt5Var3 = gt5Var2;
                c3aVar2 = c3aVar4;
                vd7Var3 = vd7Var2;
                z5 = z10;
            } else {
                uu5Var.b0();
                i25 = i3;
                vbdVar2 = vbdVar;
                c3aVar2 = c3aVar;
                z5 = z3;
                i26 = i10;
                vd7Var3 = vd7Var2;
                gt5Var3 = gt5Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: af1
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iK = nal.K(i4 | 1);
                        dbg.i(str, gt5Var, sr9Var, z5, t5hVar, xd7Var, vd7Var3, z2, i26, i25, vbdVar2, gt5Var3, c3aVar2, h1gVar, cz2Var, (uu5) obj2, iK, i5);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 3072;
        z3 = z;
        if ((i5 & 16) != 0) {
            i6 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (uu5Var.h(false)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i6 |= i7;
        }
        if ((i4 & 196608) == 0) {
            if (uu5Var.g(t5hVar)) {
                i35 = 131072;
            } else {
                i35 = 65536;
            }
            i6 |= i35;
        }
        if ((i4 & 1572864) == 0) {
            if (uu5Var.g(xd7Var)) {
                i34 = 1048576;
            } else {
                i34 = 524288;
            }
            i6 |= i34;
        }
        i8 = i5 & 128;
        if (i8 != 0) {
            i6 |= 12582912;
            vd7Var2 = vd7Var;
        } else {
            vd7Var2 = vd7Var;
            if ((i4 & 12582912) == 0) {
                if (uu5Var.g(vd7Var2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i6 |= i9;
            }
        }
        if ((i4 & 100663296) == 0) {
            if (uu5Var.h(z2)) {
                i33 = 67108864;
            } else {
                i33 = 33554432;
            }
            i6 |= i33;
        }
        if ((i4 & 805306368) == 0) {
            if ((i5 & 512) == 0) {
                i10 = i2;
                if (uu5Var.e(i10)) {
                }
                i6 |= i37;
            } else {
                i10 = i2;
            }
            i6 |= i37;
        } else {
            i10 = i2;
        }
        i11 = i5 & 1024;
        if (i11 != 0) {
            i13 = 196614;
        } else {
            if (uu5Var.e(i3)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i13 = 196608 | i12;
        }
        i14 = i5 & 2048;
        if (i14 != 0) {
            i16 = i13 | 48;
        } else {
            if (uu5Var.g(vbdVar)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i16 = i13 | i15;
        }
        i17 = i16;
        i18 = i6;
        i19 = i17 | 384;
        i20 = i5 & 8192;
        if (i20 != 0) {
            i22 = i17 | 3456;
        } else {
            if (uu5Var.g(c3aVar)) {
                i21 = 2048;
            } else {
                i21 = 1024;
            }
            i22 = i19 | i21;
        }
        i23 = i22 | (uu5Var.g(h1gVar) ? 16384 : 8192);
        i24 = 1;
        if ((i18 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (uu5Var.Y(i18 & 1, z4)) {
            uu5Var.d0();
            i27 = i4 & 1;
            obj = a13.a;
            if (i27 != 0) {
                if (i36 != 0) {
                    z3 = true;
                }
                if (i8 != 0) {
                    vd7Var2 = vd7.e;
                }
                if ((i5 & 512) != 0) {
                    if (z2) {
                        i28 = 1;
                    } else {
                        i28 = Integer.MAX_VALUE;
                    }
                    i18 &= -1879048193;
                } else {
                    i28 = i10;
                }
                if (i11 != 0) {
                    i3 = 1;
                } else {
                    i3 = i3;
                }
                if (i14 != 0) {
                    vbdVar3 = bgd.O;
                } else {
                    vbdVar3 = vbdVar;
                }
                objT = uu5Var.T();
                if (objT == obj) {
                    objT = new ta1((byte) 4);
                    uu5Var.t0(objT);
                }
                gt5 gt5Var5 = (gt5) objT;
                if (i20 != 0) {
                    c3aVar3 = null;
                } else {
                    c3aVar3 = c3aVar;
                }
                vd7Var2 = vd7Var2;
                c3aVar4 = c3aVar3;
                gt5Var2 = gt5Var5;
                vbdVar = vbdVar3;
                i29 = i18;
                z6 = false;
            } else {
                if (i36 != 0) {
                    z3 = true;
                }
                if (i8 != 0) {
                    vd7Var2 = vd7.e;
                }
                if ((i5 & 512) != 0) {
                    if (z2) {
                        i28 = 1;
                    } else {
                        i28 = Integer.MAX_VALUE;
                    }
                    i18 &= -1879048193;
                } else {
                    i28 = i10;
                }
                if (i11 != 0) {
                    i3 = 1;
                } else {
                    i3 = i3;
                }
                if (i14 != 0) {
                    vbdVar3 = bgd.O;
                } else {
                    vbdVar3 = vbdVar;
                }
                objT = uu5Var.T();
                if (objT == obj) {
                    objT = new ta1((byte) 4);
                    uu5Var.t0(objT);
                }
                gt5 gt5Var6 = (gt5) objT;
                if (i20 != 0) {
                    c3aVar3 = null;
                } else {
                    c3aVar3 = c3aVar;
                }
                vd7Var2 = vd7Var2;
                c3aVar4 = c3aVar3;
                gt5Var2 = gt5Var6;
                vbdVar = vbdVar3;
                i29 = i18;
                z6 = false;
            }
            uu5Var.s();
            i30 = i28;
            objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = tl8.B(new c4h(6, 0L, str));
                uu5Var.t0(objT2);
            }
            e4aVar = (e4a) objT2;
            c4h c4hVar3 = (c4h) e4aVar.getValue();
            i31 = i3;
            c4hVar = new c4h(new b40(str), c4hVar3.b, c4hVar3.c);
            zG = uu5Var.g(c4hVar);
            objT3 = uu5Var.T();
            if (zG) {
                objT3 = new e5(c4hVar, e4aVar, (byte) 25);
                uu5Var.t0(objT3);
            } else {
                objT3 = new e5(c4hVar, e4aVar, (byte) 25);
                uu5Var.t0(objT3);
            }
            jn4.p((et5) objT3, uu5Var);
            if ((i29 & 14) == 4) {
                z7 = true;
            } else {
                z7 = z6;
            }
            objT4 = uu5Var.T();
            if (z7) {
                objT4 = tl8.B(str);
                uu5Var.t0(objT4);
            } else {
                objT4 = tl8.B(str);
                uu5Var.t0(objT4);
            }
            e4aVar2 = (e4a) objT4;
            ww6 ww6VarB2 = xd7Var.b(z2);
            boolean z11 = !z2;
            if (z2) {
                i32 = 1;
            } else {
                i32 = i30;
                i24 = i31;
            }
            boolean zG3 = uu5Var.g(e4aVar2);
            if ((i29 & 112) == 32) {
                z6 = true;
            }
            z8 = zG3 | z6;
            objT5 = uu5Var.T();
            if (z8) {
                objT5 = new ze1(gt5Var, e4aVar, e4aVar2);
                uu5Var.t0(objT5);
            } else {
                objT5 = new ze1(gt5Var, e4aVar, e4aVar2);
                uu5Var.t0(objT5);
            }
            int i310 = i23 << 9;
            boolean z12 = z3;
            yy1.k(c4hVar, (gt5) objT5, sr9Var, t5hVar, vbdVar, gt5Var2, c3aVar4, h1gVar, z11, i32, i24, ww6VarB2, vd7Var2, z12, cz2Var, uu5Var, (i29 & 896) | ((i29 >> 6) & 7168) | (i310 & 57344) | 196608 | (3670016 & i310) | (i310 & 29360128), ((i29 >> 15) & 896) | (i29 & 7168) | (i29 & 57344) | 196608);
            i26 = i30;
            i25 = i31;
            vbdVar2 = vbdVar;
            gt5Var3 = gt5Var2;
            c3aVar2 = c3aVar4;
            vd7Var3 = vd7Var2;
            z5 = z12;
        } else {
            uu5Var.b0();
            i25 = i3;
            vbdVar2 = vbdVar;
            c3aVar2 = c3aVar;
            z5 = z3;
            i26 = i10;
            vd7Var3 = vd7Var2;
            gt5Var3 = gt5Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: af1
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(i4 | 1);
                    dbg.i(str, gt5Var, sr9Var, z5, t5hVar, xd7Var, vd7Var3, z2, i26, i25, vbdVar2, gt5Var3, c3aVar2, h1gVar, cz2Var, (uu5) obj2, iK, i5);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final void i0(lw lwVar, egi egiVar, w4h w4hVar, ww6 ww6Var, tpd tpdVar, b1h b1hVar, j27 j27Var, c4a c4aVar, fzi fziVar, c1h c1hVar, la3 la3Var) {
        jy jyVar;
        if (la3Var instanceof jy) {
            jyVar = (jy) la3Var;
            int i2 = jyVar.w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jyVar.w = i2 - Integer.MIN_VALUE;
            } else {
                jyVar = new jy(la3Var);
            }
        } else {
            jyVar = new jy(la3Var);
        }
        Object obj = jyVar.v;
        int i3 = jyVar.w;
        if (i3 == 0) {
            d26.N(obj);
            ny nyVar = new ny(c4aVar, egiVar, w4hVar, j27Var, lwVar, ww6Var, tpdVar, b1hVar, fziVar, c1hVar, null);
            jyVar.w = 1;
            if (bv3.q(jyVar, nyVar) == jc3.q) {
                return;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            d26.N(obj);
        }
        qp3.j();
    }

    public static p1a j(am7 am7Var, int i2) {
        return new p1a(am7Var, new rq1((byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final void j0(lw lwVar, egi egiVar, w4h w4hVar, ww6 ww6Var, tpd tpdVar, b1h b1hVar, c4a c4aVar, fzi fziVar, c1h c1hVar, la3 la3Var) {
        iy iyVar;
        if (la3Var instanceof iy) {
            iyVar = (iy) la3Var;
            int i2 = iyVar.w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iyVar.w = i2 - Integer.MIN_VALUE;
            } else {
                iyVar = new iy(la3Var);
            }
        } else {
            iyVar = new iy(la3Var);
        }
        iy iyVar2 = iyVar;
        Object obj = iyVar2.v;
        int i3 = iyVar2.w;
        if (i3 != 0) {
            if (i3 == 1) {
                throw lra.f(obj);
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
        } else {
            d26.N(obj);
            View view = lwVar.q;
            byte b2 = 8;
            j27 d03Var = Build.VERSION.SDK_INT >= 34 ? new d03(view, b2) : new j27(view, b2);
            iyVar2.w = 1;
            i0(lwVar, egiVar, w4hVar, ww6Var, tpdVar, b1hVar, d03Var, c4aVar, fziVar, c1hVar, iyVar2);
        }
    }

    public static final void k(lhe lheVar, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        pr9 pr9Var;
        uu5Var.k0(530127134);
        int i3 = i2 | (uu5Var.g(lheVar) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(gt5Var2) ? 256 : 128) | (uu5Var.i(gt5Var3) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.i(et5Var2) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            v2 v2Var = lheVar.i1;
            boolean zIsEmpty = v2Var.isEmpty();
            pr9 pr9Var2 = pr9.q;
            if (zIsEmpty) {
                uu5Var.i0(423003110);
                e((i3 >> 9) & 112, et5Var, uu5Var, lheVar.m1);
                uu5Var.r(false);
                uu5Var2 = uu5Var;
                pr9Var = pr9Var2;
            } else {
                uu5Var.i0(423137867);
                String str = lheVar.V0;
                Iterator<E> it = v2Var.iterator();
                long j2 = 0;
                while (it.hasNext()) {
                    j2 += ((m98) it.next()).d;
                    pr9Var2 = pr9Var2;
                }
                pr9 pr9Var3 = pr9Var2;
                String strE0 = ual.e0(R.string.settings_local_backup_folder_summary, new Object[]{str, a7e.O0(j2)}, uu5Var);
                zk4 zk4Var = sl8.a;
                pr9Var = pr9Var3;
                r4h.b(strE0, leg.J0(pr9Var3, 4.0f, 0.0f, 0.0f, 10.0f, 6), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 48, 0, 131064);
                uu5Var2 = uu5Var;
                hoe.j(null, ul8.N(567145938, new vh((Object) v2Var, (Object) gt5Var, (Object) gt5Var2, (Object) gt5Var3, (byte) 6), uu5Var2), uu5Var2, 48);
                uu5Var2.r(false);
            }
            ayc.k(uu5Var2, ttf.h(pr9Var, 12.0f));
            r(et5Var2, uu5Var2, (i3 >> 15) & 14);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) lheVar, (Object) gt5Var, (Object) gt5Var2, (Object) gt5Var3, (Object) et5Var, (Object) et5Var2, i2, (byte) 2);
        }
    }

    public static Object[] k0(int i2, Object[] objArr) {
        if (objArr.length < i2) {
            return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        }
        if (objArr.length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }

    public static final void l(hw0 hw0Var, uu5 uu5Var, int i2) {
        bz0 bz0Var;
        f0d f0dVarW;
        uu5Var.k0(553040380);
        int i3 = i2 | (uu5Var.i(hw0Var) ? 4 : 2);
        byte b2 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            String str = hw0Var.e;
            if (str != null) {
                if (!hw0Var.b || xcg.X0(str)) {
                    str = null;
                }
                if (str != null) {
                    r4h.b(str, leg.J0(pr9.q, 0.0f, 2.0f, 0.0f, 0.0f, 13), ((pl8) uu5Var.k(sl8.a)).a.s, null, qt.C(13.5d), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 24624, 0, 262120);
                }
                f0dVarW.d = bz0Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                bz0Var = new bz0(hw0Var, i2, b2);
                f0dVarW.d = bz0Var;
            }
            return;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            bz0Var = new bz0(hw0Var, i2, (byte) 2);
            f0dVarW.d = bz0Var;
        }
    }

    public static final long l0(uu5 uu5Var) {
        long j2;
        float f2;
        if (a7e.W0(uu5Var)) {
            j2 = -4294967296L;
            f2 = 0.022f;
        } else {
            j2 = -72057594037927936L;
            f2 = 0.012f;
        }
        return wl2.c(f2, j2);
    }

    public static final void m(String str, String str2, uu5 uu5Var, int i2) {
        String str3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1548486433);
        int i3 = i2 | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16);
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(v76.w(b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.f(pr9Var, 1.0f)), l0(uu5Var2), qt.e), 16.0f, 12.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            zk4 zk4Var = sl8.a;
            r4h.b(str, new xj7(1.0f, true), ((pl8) uu5Var2.k(zk4Var)).a.q, null, qt.D(15), null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, (i3 & 14) | 1597440, 0, 262056);
            ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
            str3 = str2;
            r4h.b(str3, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, qt.C(13.5d), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, ((i3 >> 3) & 14) | 24576, 0, 262122);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            str3 = str2;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hz0(str, str3, i2, (byte) 0);
        }
    }

    public static final void m0(ey1 ey1Var, Object obj) {
        ey1Var.getClass();
        if (ey1Var.c()) {
            ey1Var.f(obj);
        }
    }

    public static final void n(int i2, uu5 uu5Var, String str) {
        str.getClass();
        uu5Var.k0(-1337031469);
        int i3 = (uu5Var.g(str) ? 4 : 2) | i2;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            zk4 zk4Var = sl8.a;
            r4h.b(str, leg.F0(ttf.f(pr9.q, 1.0f), 16.0f), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, i3 & 14, 0, 131064);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yk(str, i2, (byte) 0);
        }
    }

    public static final void n0(fy1 fy1Var, Throwable th) {
        if (fy1Var.v() instanceof yca) {
            fy1Var.f(new acd(th));
        }
    }

    public static final void o(jw6 jw6Var, String str, String str2, et5 et5Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2 = uu5Var;
        jw6Var.getClass();
        str.getClass();
        str2.getClass();
        et5Var.getClass();
        uu5Var2.k0(617916931);
        int i3 = i2 | (uu5Var2.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.g(str2) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024);
        if (uu5Var2.Y(i3 & 1, (i3 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var, 15), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            rs6.a(jw6Var, null, ttf.p(pr9Var, 24.0f), akd.n(uu5Var2).s, uu5Var2, (i3 & 14) | 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var2, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            r4h.b(str, null, akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).j, uu5Var, (i3 >> 3) & 14, 0, 131066);
            r4h.b(str2, null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, (i3 >> 6) & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            rs6.a(as4.M(), null, ttf.p(pr9Var, 24.0f), akd.n(uu5Var2).s, uu5Var2, 48, 0);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 1, i2, (Object) jw6Var, (Object) str, (Object) str2, (Object) et5Var);
        }
    }

    public static final int o0(s6 s6Var, int i2) {
        s6Var.getClass();
        List list = s6Var.q;
        int i3 = 0;
        if (list != null && list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (i2 >= ((Number) it.next()).intValue() && (i3 = i3 + 1) < 0) {
                bn1.a0();
                throw null;
            }
        }
        return i3;
    }

    public static final void p(int i2, et5 et5Var, uu5 uu5Var, int i3) {
        uu5 uu5Var2;
        uu5Var.k0(361127419);
        int i4 = i3 | (uu5Var.e(i2) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.f(pr9Var, 1.0f));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarG0 = leg.G0(ayc.q(v76.w(sr9VarH, wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.y), qt.e), false, null, new hgd(0), et5Var, 11), 16.0f, 12.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            r4h.b(ual.d0(R.string.needs_attention_row, uu5Var), new xj7(1.0f, true), ((pl8) uu5Var.k(zk4Var)).a.z, null, qt.D(15), null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 1597440, 0, 262056);
            ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
            r4h.b(ual.V(R.plurals.needs_attention_titles, i2, new Object[]{Integer.valueOf(i2)}, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.z, null, qt.C(13.5d), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 24576, 0, 262122);
            uu5Var2 = uu5Var;
            rs6.a(cs4.K(), null, null, ((pl8) uu5Var2.k(zk4Var)).a.z, uu5Var2, 48, 4);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fz0(i2, et5Var, i3, (byte) 0);
        }
    }

    public static final void q(hw0 hw0Var, uu5 uu5Var, int i2) {
        String strL;
        String strL2;
        uu5Var.k0(1505107062);
        int i3 = (uu5Var.i(hw0Var) ? 4 : 2) | i2;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            Long lW0 = c6e.w0(hw0Var, ((Number) rpe.c0(uu5Var).getValue()).longValue());
            int i4 = hw0Var.i;
            String strD0 = ual.d0(R.string.backend_sheet_pending, uu5Var);
            if (i4 > 0) {
                uu5Var.i0(-813856796);
                strL = ual.V(R.plurals.pending_items_plural, i4, new Object[]{Integer.valueOf(i4)}, uu5Var);
                uu5Var.r(false);
            } else {
                strL = cg5.l(uu5Var, -813748575, R.string.backend_sheet_pending_none, uu5Var, false);
            }
            m(strD0, strL, uu5Var, 0);
            String strD1 = ual.d0(R.string.backend_sheet_last_sync, uu5Var);
            if (lW0 != null) {
                gu3 gu3Var = gu3.a;
                strL2 = gu3.l(lW0.longValue());
            } else {
                strL2 = null;
            }
            if (strL2 == null) {
                strL2 = cg5.l(uu5Var, -996074044, R.string.settings_never_synced, uu5Var, false);
            } else {
                uu5Var.i0(-996075563);
                uu5Var.r(false);
            }
            m(strD1, strL2, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bz0(hw0Var, i2, (byte) 3);
        }
    }

    public static final void r(et5 et5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-630981199);
        int i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2;
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            hoe.j(null, ul8.N(-1903406687, new v31(et5Var, ((pl8) uu5Var.k(sl8.a)).a.a, b2), uu5Var), uu5Var, 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a6(et5Var, i2, (byte) 5);
        }
    }

    public static final void s(final String str, final String str2, final boolean z, final boolean z2, final gt5 gt5Var, uu5 uu5Var, final int i2) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(363774302);
        int i3 = (uu5Var2.g(str) ? 4 : 2) | i2 | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var2.h(z2) ? 2048 : 1024;
        }
        int i4 = i3 | (uu5Var2.i(gt5Var) ? 16384 : 8192);
        if (uu5Var2.Y(i4 & 1, (i4 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(v76.w(b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.f(pr9Var, 1.0f)), l0(uu5Var2), qt.e), 16.0f, 12.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            xj7 xj7VarH = bvc.h(uu5Var2, sr9VarF0, e00Var4, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, qt.D(15), null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, (i4 & 14) | 1597440, 0, 262058);
            r4h.b(str2, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, qt.C(12.5d), null, null, 0L, null, null, qt.D(17), 0, false, 0, 0, null, null, uu5Var, ((i4 >> 3) & 14) | 24576, 48, 260074);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var, 12.0f));
            hoe.s(z, gt5Var, null, z2, null, uu5Var2, ((i4 >> 6) & 14) | ((i4 >> 9) & 112) | ((i4 << 3) & 57344), 108);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: gz0
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    dbg.s(str, str2, z, z2, gt5Var, (uu5) obj, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void t(String str, boolean z, boolean z2, boolean z3, boolean z4, gt5 gt5Var, gt5 gt5Var2, uu5 uu5Var, int i2) {
        uu5Var.k0(1502450688);
        int i3 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.h(z3) ? 2048 : 1024) | (uu5Var.h(z4) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.i(gt5Var2) ? 1048576 : 524288);
        if (uu5Var.Y(i3 & 1, (599171 & i3) != 599170)) {
            int i4 = i3 >> 3;
            s(ual.d0(R.string.settings_instant_sync, uu5Var), ual.e0(R.string.settings_instant_sync_desc, new Object[]{str}, uu5Var), z3, true, gt5Var, uu5Var, (i4 & 896) | 3072 | (i4 & 57344));
            s(ual.e0(R.string.settings_sync_deletions, new Object[]{str}, uu5Var), ual.e0(R.string.settings_sync_deletions_desc, new Object[]{str}, uu5Var), z4, !z2, gt5Var2, uu5Var, (i3 >> 6) & 58240);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ez0(str, z, z2, z3, z4, gt5Var, gt5Var2, i2, (byte) 0);
        }
    }

    public static final void u(s3h s3hVar, uu5 uu5Var, int i2) {
        uu5Var.k0(1991581797);
        byte b2 = 2;
        int i3 = (uu5Var.i(s3hVar) ? 4 : 2) | i2;
        byte b3 = 1;
        byte b4 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            int i4 = i3 & 14;
            boolean z = i4 == 4 || uu5Var.g(s3hVar);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = gzf.a(new we1(s3hVar, b2));
                uu5Var.t0(objT);
            }
            if (((Boolean) ((d5g) objT).getValue()).booleanValue()) {
                uu5Var.i0(535437134);
                boolean z2 = i4 == 4 || uu5Var.i(s3hVar);
                Object objT2 = uu5Var.T();
                if (z2 || objT2 == jy1Var) {
                    objT2 = new ff1(s3hVar, b4);
                    uu5Var.t0(objT2);
                }
                cna cnaVar = (cna) objT2;
                boolean z3 = i4 == 4 || uu5Var.i(s3hVar);
                Object objT3 = uu5Var.T();
                if (z3 || objT3 == jy1Var) {
                    objT3 = new gf1(s3hVar, b4);
                    uu5Var.t0(objT3);
                }
                u6e.g(cnaVar, rjg.b(pr9.q, s3hVar, (PointerInputEventHandler) objT3), ayc.g(40.0f, 40.0f), uu5Var, 0, 0);
                uu5Var.r(false);
            } else {
                uu5Var.i0(535820573);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xe1(s3hVar, i2, b3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void v(s3h s3hVar, uu5 uu5Var, int i2) {
        byte b2;
        int i3;
        boolean z;
        jy1 jy1Var;
        pr9 pr9Var;
        byte b3;
        Object obj;
        uu5Var.k0(2025287684);
        int i4 = (uu5Var.i(s3hVar) ? 4 : 2) | i2;
        byte b4 = 1;
        byte b5 = 0;
        if (uu5Var.Y(i4 & 1, (i4 & 3) != 2)) {
            int i5 = i4 & 14;
            boolean z2 = i5 == 4 || uu5Var.g(s3hVar);
            Object objT = uu5Var.T();
            jy1 jy1Var2 = a13.a;
            Object obj2 = objT;
            if (z2 || objT == jy1Var2) {
                m14 m14VarA = gzf.a(new we1(s3hVar, b5));
                uu5Var.t0(m14VarA);
                obj2 = m14VarA;
            }
            m1h m1hVar = (m1h) ((d5g) obj2).getValue();
            boolean z3 = m1hVar.a;
            pr9 pr9Var2 = pr9.q;
            if (z3) {
                uu5Var.i0(-354609545);
                boolean z4 = i5 == 4 || uu5Var.i(s3hVar);
                Object objT2 = uu5Var.T();
                Object obj3 = objT2;
                if (z4 || objT2 == jy1Var2) {
                    ff1 ff1Var = new ff1(s3hVar, b4);
                    uu5Var.t0(ff1Var);
                    obj3 = ff1Var;
                }
                cna cnaVar = (cna) obj3;
                xad xadVar = m1hVar.d;
                boolean z5 = m1hVar.e;
                boolean z6 = i5 == 4 || uu5Var.i(s3hVar);
                Object objT3 = uu5Var.T();
                Object obj4 = objT3;
                if (z6 || objT3 == jy1Var2) {
                    gf1 gf1Var = new gf1(s3hVar, b4);
                    uu5Var.t0(gf1Var);
                    obj4 = gf1Var;
                }
                jy1Var = jy1Var2;
                i3 = i5;
                pr9Var = pr9Var2;
                z = false;
                k2g.o(cnaVar, true, xadVar, z5, ayc.g(40.0f, 40.0f), m1hVar.c, rjg.b(pr9Var2, s3hVar, (PointerInputEventHandler) obj4), uu5Var, 48, 0);
                uu5Var.r(false);
            } else {
                i3 = i5;
                z = false;
                jy1Var = jy1Var2;
                pr9Var = pr9Var2;
                uu5Var.i0(-353981826);
                uu5Var.r(false);
            }
            boolean z7 = (i3 == 4 || uu5Var.g(s3hVar)) ? true : z ? 1 : 0;
            Object objT4 = uu5Var.T();
            jy1 jy1Var3 = jy1Var;
            if (z7 || objT4 == jy1Var3) {
                b3 = 1;
                m14 m14VarA2 = gzf.a(new we1(s3hVar, b3));
                uu5Var.t0(m14VarA2);
                obj = m14VarA2;
            } else {
                b3 = 1;
                obj = objT4;
            }
            m1h m1hVar2 = (m1h) ((d5g) obj).getValue();
            if (m1hVar2.a) {
                uu5Var.i0(-353488678);
                byte b6 = (i3 == 4 || uu5Var.i(s3hVar)) ? b3 : z ? 1 : 0;
                Object objT5 = uu5Var.T();
                Object obj5 = objT5;
                if (b6 != 0 || objT5 == jy1Var3) {
                    ff1 ff1Var2 = new ff1(s3hVar, (byte) 2);
                    uu5Var.t0(ff1Var2);
                    obj5 = ff1Var2;
                }
                cna cnaVar2 = (cna) obj5;
                byte b7 = b3;
                xad xadVar2 = m1hVar2.d;
                boolean z8 = m1hVar2.e;
                byte b8 = (i3 == 4 || uu5Var.i(s3hVar)) ? b7 : z ? 1 : 0;
                Object objT6 = uu5Var.T();
                Object obj6 = objT6;
                if (b8 != 0 || objT6 == jy1Var3) {
                    gf1 gf1Var2 = new gf1(s3hVar, (byte) 2);
                    uu5Var.t0(gf1Var2);
                    obj6 = gf1Var2;
                }
                k2g.o(cnaVar2, false, xadVar2, z8, ayc.g(40.0f, 40.0f), m1hVar2.c, rjg.b(pr9Var, s3hVar, (PointerInputEventHandler) obj6), uu5Var, 48, 0);
                uu5Var.r(z);
                b2 = z;
            } else {
                uu5Var.i0(-352863842);
                uu5Var.r(z);
                b2 = z;
            }
        } else {
            b2 = 0;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xe1(s3hVar, i2, b2);
        }
    }

    public static final void w(final jw6 jw6Var, final String str, final String str2, final boolean z, final gt5 gt5Var, boolean z2, uu5 uu5Var, final int i2, final int i3) {
        boolean z3;
        int i4;
        uu5 uu5Var2;
        final boolean z4;
        jw6Var.getClass();
        str.getClass();
        str2.getClass();
        gt5Var.getClass();
        uu5Var.k0(1893323242);
        int i5 = i2 | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192);
        int i6 = i3 & 32;
        if (i6 != 0) {
            i4 = i5 | 196608;
            z3 = z2;
        } else {
            z3 = z2;
            i4 = i5 | (uu5Var.h(z3) ? 131072 : 65536);
        }
        int i7 = i4;
        byte b2 = 0;
        if (uu5Var.Y(i7 & 1, (74899 & i7) != 74898)) {
            boolean z5 = i6 != 0 ? true : z3;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            boolean z6 = ((57344 & i7) == 16384) | ((i7 & 7168) == 2048);
            Object objT = uu5Var.T();
            if (z6 || objT == a13.a) {
                objT = new sk(b2, gt5Var, z);
                uu5Var.t0(objT);
            }
            boolean z7 = z5;
            sr9 sr9VarF0 = leg.F0(ayc.q(sr9VarF, z5, null, null, (et5) objT, 14), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z8 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z8) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6Var, null, ttf.p(pr9Var, 24.0f), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var, (i7 & 14) | 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, xj7VarH);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, (i7 >> 3) & 14, 0, 131066);
            int i8 = i7 >> 6;
            r4h.b(str2, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, i8 & 14, 0, 131066);
            uu5Var.r(true);
            ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
            uu5Var2 = uu5Var;
            lt4.g(z, gt5Var, null, z7, uu5Var2, ((i7 >> 9) & 126) | (i8 & 7168), 4);
            uu5Var2.r(true);
            z4 = z7;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            z4 = z3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, str2, z, gt5Var, z4, i2, i3) { // from class: uk
                public final /* synthetic */ String t;
                public final /* synthetic */ String u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ gt5 w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ byte y;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.y = i3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    dbg.w(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK, this.y);
                    return woi.a;
                }
            };
        }
    }

    public static final void x(int i2, int i3, gt5 gt5Var, uu5 uu5Var) {
        int i4;
        gt5 gt5Var2;
        uu5 uu5Var2 = uu5Var;
        gt5Var.getClass();
        uu5Var2.k0(-2024257441);
        int i5 = i3 | (uu5Var2.e(i2) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16);
        if (uu5Var2.Y(i5 & 1, (i5 & 19) != 18)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            List listO = bn1.O(0, 25, 50, 75, 100);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new rd(e4aVar, (byte) 1);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarF1 = leg.F0(ayc.q(sr9VarF2, false, null, null, (et5) objT2, 15), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            jw6 jw6VarB = yg7.f;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.Opacity", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarE = cg5.e(17.66f, 8.0f, 12.0f, 2.35f);
                q6bVarE.h(6.34f, 8.0f);
                q6bVarE.d(4.78f, 9.56f, 4.0f, 11.64f, 4.0f, 13.64f);
                q6bVarE.m(0.78f, 4.11f, 2.34f, 5.67f);
                q6bVarE.m(3.61f, 2.35f, 5.66f, 2.35f);
                q6bVarE.m(4.1f, -0.79f, 5.66f, -2.35f);
                q6bVarE.l(20.0f, 15.64f, 20.0f, 13.64f);
                q6bVarE.l(19.22f, 9.56f, 17.66f, 8.0f);
                q6bVarE.c();
                q6bVarE.j(6.0f, 14.0f);
                q6bVarE.e(0.01f, -2.0f, 0.62f, -3.27f, 1.76f, -4.4f);
                q6bVarE.h(12.0f, 5.27f);
                q6bVarE.i(4.24f, 4.38f);
                q6bVarE.d(17.38f, 10.77f, 17.99f, 12.0f, 18.0f, 14.0f);
                q6bVarE.f(6.0f);
                q6bVarE.c();
                iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                yg7.f = jw6VarB;
            }
            rs6.a(jw6VarB, null, ttf.p(pr9Var, 24.0f), akd.n(uu5Var).s, uu5Var, 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var, 1.0f, true);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, xj7VarH);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF4);
            r4h.b(ual.d0(R.string.settings_widget_opacity_title, uu5Var), null, akd.n(uu5Var).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).j, uu5Var, 0, 0, 131066);
            r4h.b(ual.e0(R.string.settings_widget_opacity_value, new Object[]{Integer.valueOf(i2)}, uu5Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
            uu5Var.r(true);
            rs6.a(gq4.R(), null, a7e.J0(ttf.p(pr9Var, 24.0f), ((Boolean) e4aVar.getValue()).booleanValue(), uu5Var), akd.n(uu5Var).s, uu5Var, 48, 0);
            uu5Var.r(true);
            i4 = i2;
            gt5Var2 = gt5Var;
            ul8.f(((Boolean) e4aVar.getValue()).booleanValue(), null, qr4.d(null, 15).a(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2)), qr4.m(null, 15).a(qr4.g(ayc.o0(120, 0, et9.a, 2), 0.0f, 2)), null, ul8.N(-459360851, new wk(listO, i4, gt5Var2, (byte) 0), uu5Var), uu5Var, 1572870, 18);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            i4 = i2;
            gt5Var2 = gt5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xk(i4, i3, gt5Var2);
        }
    }

    public static final b1d y(gca gcaVar, dh7 dh7Var, b1d b1dVar) {
        return b1dVar.m(gcaVar.W(dh7Var, false).g());
    }

    public static final sr9 z(sr9 sr9Var, ut5 ut5Var) {
        return sr9Var.K(new pi(ut5Var));
    }
}
