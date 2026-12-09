package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import j$.time.ZonedDateTime;
import j$.time.format.DateTimeFormatter;
import j$.time.format.DateTimeParseException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class ybl extends bbl {
    public long v;
    public long w;

    public static boolean E0(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static boolean F0(rok rokVar, int i) {
        if (i < (((yok) rokVar).u << 6)) {
            return (((Long) ((yok) rokVar).get(i / 64)).longValue() & (1 << (i % 64))) != 0;
        }
        return false;
    }

    public static ArrayList G0(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i << 6) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static eok L0(eok eokVar, byte[] bArr) throws vok {
        aok aokVarA = aok.a();
        if (aokVarA != null) {
            eokVar.getClass();
            eokVar.g(bArr, bArr.length, aokVarA);
            return eokVar;
        }
        eokVar.getClass();
        int length = bArr.length;
        int i = knk.a;
        eokVar.g(bArr, length, aok.b);
        return eokVar;
    }

    public static int M0(String str, i7l i7lVar) {
        for (int i = 0; i < ((k7l) i7lVar.t).X1(); i++) {
            if (str.equals(((k7l) i7lVar.t).Y1(i).v())) {
                return i;
            }
        }
        return -1;
    }

    public static Bundle[] e0(sok sokVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = sokVar.iterator();
        while (it.hasNext()) {
            v6l v6lVar = (v6l) it.next();
            if (v6lVar != null) {
                Bundle bundle = new Bundle();
                for (v6l v6lVar2 : v6lVar.D()) {
                    if (v6lVar2.v()) {
                        bundle.putString(v6lVar2.u(), v6lVar2.w());
                    } else if (v6lVar2.x()) {
                        bundle.putLong(v6lVar2.u(), v6lVar2.y());
                    } else if (v6lVar2.B()) {
                        bundle.putDouble(v6lVar2.u(), v6lVar2.C());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static HashMap f0(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(f0((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            Object obj2 = arrayList2.get(i);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(f0((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(f0((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static itk g0(jkk jkkVar) {
        Object obj;
        Bundle bundleH0 = h0(jkkVar.c, true);
        String string = (!bundleH0.containsKey("_o") || (obj = bundleH0.get("_o")) == null) ? "app" : obj.toString();
        String strE0 = zsk.e0(jkkVar.a, jn4.k, jn4.n);
        if (strE0 == null) {
            strE0 = jkkVar.a;
        }
        return new itk(strE0, new wsk(bundleH0), string, jkkVar.b, 0L);
    }

    public static Bundle h0(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(h0((Map) arrayList.get(i), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static final void l0(k6l k6lVar, String str, Long l) {
        List listH = k6lVar.h();
        int i = 0;
        while (true) {
            if (i >= listH.size()) {
                i = -1;
                break;
            } else if (str.equals(((v6l) listH.get(i)).u())) {
                break;
            } else {
                i++;
            }
        }
        t6l t6lVarF = v6l.F();
        t6lVarF.h(str);
        t6lVarF.j(l.longValue());
        if (i < 0) {
            k6lVar.l(t6lVarF);
        } else {
            k6lVar.c();
            ((n6l) k6lVar.t).K(i, (v6l) t6lVarF.e());
        }
    }

    public static final Bundle m0(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v6l v6lVar = (v6l) it.next();
            String strU = v6lVar.u();
            if (v6lVar.B()) {
                bundle.putDouble(strU, v6lVar.C());
            } else if (v6lVar.z()) {
                bundle.putFloat(strU, v6lVar.A());
            } else if (v6lVar.v()) {
                bundle.putString(strU, v6lVar.w());
            } else if (v6lVar.x()) {
                bundle.putLong(strU, v6lVar.y());
            }
        }
        return bundle;
    }

    public static final v6l n0(String str, n6l n6lVar) {
        for (v6l v6lVar : n6lVar.v()) {
            if (v6lVar.u().equals(str)) {
                return v6lVar;
            }
        }
        return null;
    }

    public static final String o0(String str, Map map) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (entry.getValue() == null || ((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    public static final void r0(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    public static final String s0(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable t0(v6l v6lVar) {
        if (v6lVar.v()) {
            return v6lVar.w();
        }
        if (v6lVar.x()) {
            return Long.valueOf(v6lVar.y());
        }
        if (v6lVar.B()) {
            return Double.valueOf(v6lVar.C());
        }
        if (v6lVar.E() > 0) {
            return e0((sok) v6lVar.D());
        }
        return null;
    }

    public static final void u0(StringBuilder sb, String str, r7l r7lVar) {
        if (r7lVar == null) {
            return;
        }
        r0(3, sb);
        sb.append(str);
        sb.append(" {\n");
        if (r7lVar.w() != 0) {
            r0(4, sb);
            sb.append("results: ");
            int i = 0;
            for (Long l : r7lVar.v()) {
                int i2 = i + 1;
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i = i2;
            }
            sb.append('\n');
        }
        if (r7lVar.u() != 0) {
            r0(4, sb);
            sb.append("status: ");
            int i3 = 0;
            for (Long l2 : r7lVar.t()) {
                int i4 = i3 + 1;
                if (i3 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i3 = i4;
            }
            sb.append('\n');
        }
        if (r7lVar.y() != 0) {
            r0(4, sb);
            sb.append("dynamic_filter_timestamps: {");
            int i5 = 0;
            for (i6l i6lVar : r7lVar.x()) {
                int i6 = i5 + 1;
                if (i5 != 0) {
                    sb.append(", ");
                }
                sb.append(i6lVar.t() ? Integer.valueOf(i6lVar.u()) : null);
                sb.append(':');
                sb.append(i6lVar.v() ? Long.valueOf(i6lVar.w()) : null);
                i5 = i6;
            }
            sb.append("}\n");
        }
        if (r7lVar.A() != 0) {
            r0(4, sb);
            sb.append("sequence_filter_timestamps: {");
            int i7 = 0;
            for (t7l t7lVar : r7lVar.z()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(t7lVar.t() ? Integer.valueOf(t7lVar.u()) : null);
                sb.append(": [");
                Iterator it = t7lVar.v().iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i10 = i9 + 1;
                    if (i9 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i9 = i10;
                }
                sb.append(']');
                i7 = i8;
            }
            sb.append("}\n");
        }
        r0(3, sb);
        sb.append("}\n");
    }

    public static final void v0(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        r0(i + 1, sb);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static final void w0(StringBuilder sb, int i, String str, f3l f3lVar) {
        String str2;
        if (f3lVar == null) {
            return;
        }
        r0(i, sb);
        sb.append(str);
        sb.append(" {\n");
        if (f3lVar.t()) {
            int iD = f3lVar.D();
            if (iD == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iD == 2) {
                str2 = "LESS_THAN";
            } else if (iD != 3) {
                str2 = iD != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            v0(sb, i, "comparison_type", str2);
        }
        if (f3lVar.u()) {
            v0(sb, i, "match_as_float", Boolean.valueOf(f3lVar.v()));
        }
        if (f3lVar.w()) {
            v0(sb, i, "comparison_value", f3lVar.x());
        }
        if (f3lVar.y()) {
            v0(sb, i, "min_comparison_value", f3lVar.z());
        }
        if (f3lVar.A()) {
            v0(sb, i, "max_comparison_value", f3lVar.B());
        }
        r0(i, sb);
        sb.append("}\n");
    }

    public final int A0(String str, byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        try {
            Iterator it = ((g7l) ((e7l) L0(g7l.A(), bArr)).e()).t().iterator();
            int iU1 = 0;
            while (it.hasNext()) {
                iU1 += ((k7l) it.next()).U1();
            }
            return iU1;
        } catch (IOException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.x.c(str, e, "Failed to parse MeasurementBatch for diagnostics. appId");
            return 0;
        }
    }

    public final String B0(g7l g7lVar) {
        String str;
        String str2;
        String str3;
        r5l r5lVarN0;
        StringBuilder sbH = q8k.h("\nbatch {\n");
        if (g7lVar.y()) {
            v0(sbH, 0, "upload_subdomain", g7lVar.z());
        }
        if (g7lVar.w()) {
            v0(sbH, 0, "sgtm_join_id", g7lVar.x());
        }
        for (k7l k7lVar : g7lVar.t()) {
            if (k7lVar != null) {
                r0(1, sbH);
                sbH.append("bundle {\n");
                if (k7lVar.T()) {
                    v0(sbH, 1, "protocol_version", Integer.valueOf(k7lVar.T0()));
                }
                f4l f4lVar = (f4l) this.q;
                zrk zrkVar = f4lVar.v;
                r1l r1lVar = f4lVar.B;
                if (zrkVar.j0(k7lVar.t(), z0l.L0) && k7lVar.B0()) {
                    v0(sbH, 1, "session_stitching_token", k7lVar.C0());
                }
                v0(sbH, 1, "platform", k7lVar.j2());
                if (k7lVar.v()) {
                    v0(sbH, 1, "gmp_version", Long.valueOf(k7lVar.w()));
                }
                if (k7lVar.x()) {
                    v0(sbH, 1, "uploading_gmp_version", Long.valueOf(k7lVar.y()));
                }
                if (k7lVar.x0()) {
                    v0(sbH, 1, "dynamite_version", Long.valueOf(k7lVar.y0()));
                }
                if (k7lVar.P()) {
                    v0(sbH, 1, "config_version", Long.valueOf(k7lVar.Q()));
                }
                v0(sbH, 1, "gmp_app_id", k7lVar.I());
                v0(sbH, 1, "app_id", k7lVar.t());
                v0(sbH, 1, "app_version", k7lVar.u());
                if (k7lVar.N()) {
                    v0(sbH, 1, "app_version_major", Integer.valueOf(k7lVar.O()));
                }
                v0(sbH, 1, "firebase_instance_id", k7lVar.M());
                if (k7lVar.D()) {
                    v0(sbH, 1, "dev_cert_hash", Long.valueOf(k7lVar.E()));
                }
                v0(sbH, 1, "app_store", k7lVar.p2());
                if (k7lVar.Z1()) {
                    v0(sbH, 1, "upload_timestamp_millis", Long.valueOf(k7lVar.a2()));
                }
                if (k7lVar.b2()) {
                    v0(sbH, 1, "start_timestamp_millis", Long.valueOf(k7lVar.c2()));
                }
                if (k7lVar.d2()) {
                    v0(sbH, 1, "end_timestamp_millis", Long.valueOf(k7lVar.e2()));
                }
                if (k7lVar.f2()) {
                    v0(sbH, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(k7lVar.g2()));
                }
                if (k7lVar.h2()) {
                    v0(sbH, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(k7lVar.i2()));
                }
                v0(sbH, 1, "app_instance_id", k7lVar.C());
                v0(sbH, 1, "resettable_device_id", k7lVar.z());
                v0(sbH, 1, "ds_id", k7lVar.S());
                if (k7lVar.A()) {
                    v0(sbH, 1, "limited_ad_tracking", Boolean.valueOf(k7lVar.B()));
                }
                if (k7lVar.w0() > 0) {
                    String strJoin = TextUtils.join(", ", k7lVar.v0());
                    StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
                    sb.append('[');
                    sb.append(strJoin);
                    sb.append(']');
                    v0(sbH, 1, "config_flags", sb.toString());
                }
                v0(sbH, 1, "os_version", k7lVar.k2());
                v0(sbH, 1, "device_model", k7lVar.l2());
                v0(sbH, 1, "user_default_language", k7lVar.m2());
                if (k7lVar.n2()) {
                    v0(sbH, 1, "time_zone_offset_minutes", Integer.valueOf(k7lVar.o2()));
                }
                if (k7lVar.F()) {
                    v0(sbH, 1, "bundle_sequential_index", Integer.valueOf(k7lVar.G()));
                }
                if (k7lVar.O0()) {
                    v0(sbH, 1, "delivery_index", Integer.valueOf(k7lVar.P0()));
                }
                if (k7lVar.J()) {
                    v0(sbH, 1, "service_upload", Boolean.valueOf(k7lVar.K()));
                }
                v0(sbH, 1, "health_monitor", k7lVar.H());
                if (k7lVar.t0()) {
                    v0(sbH, 1, "retry_counter", Integer.valueOf(k7lVar.u0()));
                }
                if (k7lVar.z0()) {
                    v0(sbH, 1, "consent_signals", k7lVar.A0());
                }
                if (k7lVar.H0()) {
                    v0(sbH, 1, "is_dma_region", Boolean.valueOf(k7lVar.I0()));
                }
                if (k7lVar.J0()) {
                    v0(sbH, 1, "core_platform_services", k7lVar.K0());
                }
                if (k7lVar.F0()) {
                    v0(sbH, 1, "consent_diagnostics", k7lVar.G0());
                }
                if (k7lVar.D0()) {
                    v0(sbH, 1, "target_os_version", Long.valueOf(k7lVar.E0()));
                }
                krk.t.get();
                if (f4lVar.v.j0(k7lVar.t(), z0l.M0)) {
                    v0(sbH, 1, "ad_services_version", Integer.valueOf(k7lVar.L0()));
                    if (k7lVar.M0() && (r5lVarN0 = k7lVar.N0()) != null) {
                        r0(2, sbH);
                        sbH.append("attribution_eligibility_status {\n");
                        v0(sbH, 2, "eligible", Boolean.valueOf(r5lVarN0.t()));
                        v0(sbH, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(r5lVarN0.u()));
                        v0(sbH, 2, "pre_r", Boolean.valueOf(r5lVarN0.v()));
                        v0(sbH, 2, "r_extensions_too_old", Boolean.valueOf(r5lVarN0.w()));
                        v0(sbH, 2, "adservices_extension_too_old", Boolean.valueOf(r5lVarN0.x()));
                        v0(sbH, 2, "ad_storage_not_allowed", Boolean.valueOf(r5lVarN0.y()));
                        v0(sbH, 2, "measurement_manager_disabled", Boolean.valueOf(r5lVarN0.z()));
                        r0(2, sbH);
                        sbH.append("}\n");
                    }
                }
                if (k7lVar.Q0()) {
                    m5l m5lVarR0 = k7lVar.R0();
                    r0(2, sbH);
                    sbH.append("ad_campaign_info {\n");
                    if (m5lVarR0.G()) {
                        v0(sbH, 2, "deep_link_gclid", m5lVarR0.H());
                    }
                    if (m5lVarR0.I()) {
                        v0(sbH, 2, "deep_link_gbraid", m5lVarR0.J());
                    }
                    if (m5lVarR0.K()) {
                        v0(sbH, 2, "deep_link_gad_source", m5lVarR0.L());
                    }
                    if (m5lVarR0.W()) {
                        v0(sbH, 2, "deep_link_url", m5lVarR0.X());
                    }
                    if (m5lVarR0.M()) {
                        v0(sbH, 2, "deep_link_session_millis", Long.valueOf(m5lVarR0.N()));
                    }
                    if (m5lVarR0.O()) {
                        v0(sbH, 2, "market_referrer_gclid", m5lVarR0.P());
                    }
                    if (m5lVarR0.Q()) {
                        v0(sbH, 2, "market_referrer_gbraid", m5lVarR0.R());
                    }
                    if (m5lVarR0.S()) {
                        v0(sbH, 2, "market_referrer_gad_source", m5lVarR0.T());
                    }
                    if (m5lVarR0.U()) {
                        v0(sbH, 2, "market_referrer_click_millis", Long.valueOf(m5lVarR0.V()));
                    }
                    r0(2, sbH);
                    sbH.append("}\n");
                }
                if (k7lVar.V()) {
                    v0(sbH, 1, "batching_timestamp_millis", Long.valueOf(k7lVar.W()));
                }
                if (k7lVar.S0()) {
                    b8l b8lVarU = k7lVar.U();
                    r0(2, sbH);
                    sbH.append("sgtm_diagnostics {\n");
                    int iX = b8lVarU.x();
                    if (iX == 1) {
                        str2 = "UPLOAD_TYPE_UNKNOWN";
                    } else if (iX == 2) {
                        str2 = "GA_UPLOAD";
                    } else if (iX != 3) {
                        str2 = iX != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD";
                    } else {
                        str2 = "SDK_CLIENT_UPLOAD";
                    }
                    v0(sbH, 2, "upload_type", str2);
                    v0(sbH, 2, "client_upload_eligibility", q8k.k(b8lVarU.t()));
                    int iY = b8lVarU.y();
                    if (iY == 1) {
                        str3 = "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN";
                    } else if (iY == 2) {
                        str3 = "SERVICE_UPLOAD_ELIGIBLE";
                    } else if (iY == 3) {
                        str3 = "NOT_IN_ROLLOUT";
                    } else if (iY != 4) {
                        str3 = iY != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO";
                    } else {
                        str3 = "MISSING_SGTM_SETTINGS";
                    }
                    v0(sbH, 2, "service_upload_eligibility", str3);
                    r0(2, sbH);
                    sbH.append("}\n");
                }
                if (k7lVar.X()) {
                    f6l f6lVarY = k7lVar.Y();
                    r0(2, sbH);
                    sbH.append("consent_info_extra {\n");
                    for (c6l c6lVar : f6lVarY.t()) {
                        r0(3, sbH);
                        sbH.append("limited_data_modes {\n");
                        int iT = c6lVar.t();
                        if (iT == 1) {
                            str = "CONSENT_TYPE_UNSPECIFIED";
                        } else if (iT == 2) {
                            str = "AD_STORAGE";
                        } else if (iT != 3) {
                            str = iT != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA";
                        } else {
                            str = "ANALYTICS_STORAGE";
                        }
                        v0(sbH, 3, "type", str);
                        int iU = c6lVar.u();
                        v0(sbH, 3, "mode", iU != 1 ? iU != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        r0(3, sbH);
                        sbH.append("}\n");
                    }
                    r0(2, sbH);
                    sbH.append("}\n");
                }
                sok<e8l> sokVarW1 = k7lVar.W1();
                if (sokVarW1 != null) {
                    for (e8l e8lVar : sokVarW1) {
                        if (e8lVar != null) {
                            r0(2, sbH);
                            sbH.append("user_property {\n");
                            v0(sbH, 2, "set_timestamp_millis", e8lVar.t() ? Long.valueOf(e8lVar.u()) : null);
                            v0(sbH, 2, "name", r1lVar.c(e8lVar.v()));
                            v0(sbH, 2, "string_value", e8lVar.x());
                            v0(sbH, 2, "int_value", e8lVar.y() ? Long.valueOf(e8lVar.z()) : null);
                            v0(sbH, 2, "double_value", e8lVar.A() ? Double.valueOf(e8lVar.B()) : null);
                            r0(2, sbH);
                            sbH.append("}\n");
                        }
                    }
                }
                sok<u5l> sokVarL = k7lVar.L();
                if (sokVarL != null) {
                    for (u5l u5lVar : sokVarL) {
                        if (u5lVar != null) {
                            r0(2, sbH);
                            sbH.append("audience_membership {\n");
                            if (u5lVar.t()) {
                                v0(sbH, 2, "audience_id", Integer.valueOf(u5lVar.u()));
                            }
                            if (u5lVar.y()) {
                                v0(sbH, 2, "new_audience", Boolean.valueOf(u5lVar.z()));
                            }
                            u0(sbH, "current_data", u5lVar.v());
                            if (u5lVar.w()) {
                                u0(sbH, "previous_data", u5lVar.x());
                            }
                            r0(2, sbH);
                            sbH.append("}\n");
                        }
                    }
                }
                List<n6l> listR1 = k7lVar.R1();
                if (listR1 != null) {
                    for (n6l n6lVar : listR1) {
                        if (n6lVar != null) {
                            r0(2, sbH);
                            sbH.append("event {\n");
                            v0(sbH, 2, "name", r1lVar.a(n6lVar.y()));
                            if (n6lVar.z()) {
                                v0(sbH, 2, "timestamp_millis", Long.valueOf(n6lVar.A()));
                            }
                            if (n6lVar.F()) {
                                v0(sbH, 2, "corrected_timestamp_millis", Long.valueOf(n6lVar.G()));
                            }
                            if (n6lVar.B()) {
                                v0(sbH, 2, "previous_timestamp_millis", Long.valueOf(n6lVar.C()));
                            }
                            if (n6lVar.D()) {
                                v0(sbH, 2, "count", Integer.valueOf(n6lVar.E()));
                            }
                            if (n6lVar.w() != 0) {
                                p0(sbH, 2, (sok) n6lVar.v());
                            }
                            r0(2, sbH);
                            sbH.append("}\n");
                        }
                    }
                }
                r0(1, sbH);
                sbH.append("}\n");
            }
        }
        sbH.append("} // End-of-batch\n");
        return sbH.toString();
    }

    public final String C0(i3l i3lVar) {
        StringBuilder sbH = q8k.h("\nproperty_filter {\n");
        if (i3lVar.t()) {
            v0(sbH, 0, "filter_id", Integer.valueOf(i3lVar.u()));
        }
        v0(sbH, 0, "property_name", ((f4l) this.q).B.c(i3lVar.v()));
        String strS0 = s0(i3lVar.x(), i3lVar.y(), i3lVar.A());
        if (!strS0.isEmpty()) {
            v0(sbH, 0, "filter_type", strS0);
        }
        q0(sbH, 1, i3lVar.w());
        sbH.append("}\n");
        return sbH.toString();
    }

    public final Parcelable D0(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (wjd unused) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.x.a("Failed to load parcelable from buffer");
        } finally {
            parcelObtain.recycle();
        }
        return parcelable;
    }

    public final List H0(rok rokVar, List list) {
        int i;
        f4l f4lVar = (f4l) this.q;
        ArrayList arrayList = new ArrayList(rokVar);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.A.b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.A.c(num, Integer.valueOf(arrayList.size()), "Ignoring bit index greater than bitSet size");
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    public final boolean I0(long j, long j2) {
        if (j == 0 || j2 <= 0) {
            return true;
        }
        ((f4l) this.q).C.getClass();
        return Math.abs(System.currentTimeMillis() - j) > j2;
    }

    public final long J0(byte[] bArr) {
        ual.p(bArr);
        f4l f4lVar = (f4l) this.q;
        gcl gclVar = f4lVar.A;
        f4l.k(gclVar);
        gclVar.P();
        MessageDigest messageDigestU0 = gcl.u0();
        if (messageDigestU0 != null) {
            return gcl.v0(messageDigestU0.digest(bArr));
        }
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.x.a("Failed to get MD5");
        return 0L;
    }

    public final byte[] K0(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.x.b("Failed to gzip content", e);
            throw e;
        }
    }

    public final void i0(Map map) {
        long epochMilli;
        f4l f4lVar = (f4l) this.q;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            String strO0 = o0("Date", map);
            if (TextUtils.isEmpty(strO0)) {
                return;
            }
            if (i >= 26) {
                try {
                    epochMilli = ZonedDateTime.parse(strO0, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli();
                } catch (DateTimeParseException unused) {
                    k2l k2lVar = f4lVar.x;
                    f4l.m(k2lVar);
                    k2lVar.A.b("Unable to parse header time, time", strO0);
                    epochMilli = 0;
                }
            } else {
                epochMilli = 0;
            }
            if (epochMilli > 0) {
                f4lVar.C.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                P();
                if (this.w == 0) {
                    this.v = jElapsedRealtime;
                    this.w = epochMilli;
                }
            }
        }
    }

    public final long j0(long j) {
        P();
        long j2 = this.w;
        if (j2 == 0 || j == 0) {
            return 0L;
        }
        return (j2 - this.v) + j;
    }

    public final void k0(String str, long j) throws Throwable {
        sbl sblVar = this.t;
        i0l i0lVar = sblVar.C;
        f4l f4lVar = (f4l) this.q;
        P();
        if (j == 0) {
            if (f4lVar.v.j0(null, z0l.S0)) {
                i0lVar.a(1, str, "gct_zero_elapsed", null);
                return;
            }
            wzk wzkVar = sblVar.u;
            sbl.W(wzkVar);
            wzkVar.K0(1L, 0L, str, "gct_zero_elapsed", "");
            return;
        }
        if (this.w == 0) {
            if (f4lVar.v.j0(null, z0l.S0)) {
                i0lVar.a(1, str, "gct_zero_reference", null);
                return;
            }
            wzk wzkVar2 = sblVar.u;
            sbl.W(wzkVar2);
            wzkVar2.K0(1L, 0L, str, "gct_zero_reference", "");
        }
    }

    public final void p0(StringBuilder sb, int i, sok sokVar) {
        if (sokVar != null) {
            int i2 = i + 1;
            Iterator it = sokVar.iterator();
            while (it.hasNext()) {
                v6l v6lVar = (v6l) it.next();
                if (v6lVar != null) {
                    r0(i2, sb);
                    sb.append("param {\n");
                    v0(sb, i2, "name", v6lVar.t() ? ((f4l) this.q).B.b(v6lVar.u()) : null);
                    v0(sb, i2, "string_value", v6lVar.v() ? v6lVar.w() : null);
                    v0(sb, i2, "int_value", v6lVar.x() ? Long.valueOf(v6lVar.y()) : null);
                    v0(sb, i2, "double_value", v6lVar.B() ? Double.valueOf(v6lVar.C()) : null);
                    if (v6lVar.E() > 0) {
                        p0(sb, i2, (sok) v6lVar.D());
                    }
                    r0(i2, sb);
                    sb.append("}\n");
                }
            }
        }
    }

    public final void q0(StringBuilder sb, int i, a3l a3lVar) {
        String str;
        if (a3lVar == null) {
            return;
        }
        r0(i, sb);
        sb.append("filter {\n");
        if (a3lVar.x()) {
            v0(sb, i, "complement", Boolean.valueOf(a3lVar.y()));
        }
        if (a3lVar.z()) {
            v0(sb, i, "param_name", ((f4l) this.q).B.b(a3lVar.A()));
        }
        if (a3lVar.t()) {
            int i2 = i + 1;
            n3l n3lVarU = a3lVar.u();
            if (n3lVarU != null) {
                r0(i2, sb);
                sb.append("string_filter {\n");
                if (n3lVarU.t()) {
                    switch (n3lVarU.B()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    v0(sb, i2, "match_type", str);
                }
                if (n3lVarU.u()) {
                    v0(sb, i2, "expression", n3lVarU.v());
                }
                if (n3lVarU.w()) {
                    v0(sb, i2, "case_sensitive", Boolean.valueOf(n3lVarU.x()));
                }
                if (n3lVarU.z() > 0) {
                    r0(i + 2, sb);
                    sb.append("expression_list {\n");
                    for (String str2 : n3lVarU.y()) {
                        r0(i + 3, sb);
                        sb.append(str2);
                        sb.append('\n');
                    }
                    sb.append("}\n");
                }
                r0(i2, sb);
                sb.append("}\n");
            }
        }
        if (a3lVar.v()) {
            w0(sb, i + 1, "number_filter", a3lVar.w());
        }
        r0(i, sb);
        sb.append("}\n");
    }

    public final void x0(c8l c8lVar, Object obj) {
        c8lVar.c();
        ((e8l) c8lVar.t).G();
        c8lVar.c();
        ((e8l) c8lVar.t).I();
        c8lVar.c();
        ((e8l) c8lVar.t).K();
        if (obj instanceof String) {
            c8lVar.c();
            ((e8l) c8lVar.t).F((String) obj);
        } else if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            c8lVar.c();
            ((e8l) c8lVar.t).H(jLongValue);
        } else if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            c8lVar.c();
            ((e8l) c8lVar.t).J(dDoubleValue);
        } else {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.x.b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    public final void y0(t6l t6lVar, Object obj) {
        t6lVar.c();
        ((v6l) t6lVar.t).I();
        t6lVar.c();
        ((v6l) t6lVar.t).K();
        t6lVar.c();
        ((v6l) t6lVar.t).M();
        t6lVar.c();
        ((v6l) t6lVar.t).P();
        if (obj instanceof String) {
            t6lVar.i((String) obj);
            return;
        }
        if (obj instanceof Long) {
            t6lVar.j(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            t6lVar.c();
            ((v6l) t6lVar.t).L(dDoubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.x.b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                t6l t6lVarF = v6l.F();
                for (String str : bundle.keySet()) {
                    t6l t6lVarF2 = v6l.F();
                    t6lVarF2.h(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        t6lVarF2.j(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        t6lVarF2.i((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double dDoubleValue2 = ((Double) obj2).doubleValue();
                        t6lVarF2.c();
                        ((v6l) t6lVarF2.t).L(dDoubleValue2);
                    }
                    t6lVarF.c();
                    ((v6l) t6lVarF.t).N((v6l) t6lVarF2.e());
                }
                if (((v6l) t6lVarF.t).E() > 0) {
                    arrayList.add((v6l) t6lVarF.e());
                }
            }
        }
        t6lVar.c();
        ((v6l) t6lVar.t).O(arrayList);
    }

    public final n6l z0(rsk rskVar) {
        k6l k6lVarJ = n6l.J();
        long j = rskVar.f;
        k6lVarJ.c();
        ((n6l) k6lVarJ.t).R(j);
        long j2 = rskVar.e;
        k6lVarJ.c();
        ((n6l) k6lVarJ.t).t(j2);
        Bundle bundle = rskVar.g.q;
        for (String str : bundle.keySet()) {
            t6l t6lVarF = v6l.F();
            t6lVarF.h(str);
            Object obj = bundle.get(str);
            ual.p(obj);
            y0(t6lVarF, obj);
            k6lVarJ.l(t6lVarF);
        }
        String str2 = rskVar.c;
        if (!TextUtils.isEmpty(str2) && bundle.get("_o") == null) {
            t6l t6lVarF2 = v6l.F();
            t6lVarF2.h("_o");
            t6lVarF2.i(str2);
            k6lVarJ.k((v6l) t6lVarF2.e());
        }
        return (n6l) k6lVarJ.e();
    }

    @Override // defpackage.bbl
    public final void d0() {
    }
}
