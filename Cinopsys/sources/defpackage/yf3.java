package defpackage;

import android.util.Base64;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yf3 {
    public static final ehd a;

    static {
        sa7 sa7Var = new sa7();
        tm0 tm0Var = tm0.a;
        sa7Var.a(vf3.class, tm0Var);
        sa7Var.a(qo0.class, tm0Var);
        bn0 bn0Var = bn0.a;
        sa7Var.a(uf3.class, bn0Var);
        sa7Var.a(cp0.class, bn0Var);
        ym0 ym0Var = ym0.a;
        sa7Var.a(cf3.class, ym0Var);
        sa7Var.a(dp0.class, ym0Var);
        zm0 zm0Var = zm0.a;
        sa7Var.a(bf3.class, zm0Var);
        sa7Var.a(ep0.class, zm0Var);
        rn0 rn0Var = rn0.a;
        sa7Var.a(tf3.class, rn0Var);
        sa7Var.a(dq0.class, rn0Var);
        qn0 qn0Var = qn0.a;
        sa7Var.a(sf3.class, qn0Var);
        sa7Var.a(cq0.class, qn0Var);
        an0 an0Var = an0.a;
        sa7Var.a(df3.class, an0Var);
        sa7Var.a(gp0.class, an0Var);
        ln0 ln0Var = ln0.a;
        sa7Var.a(rf3.class, ln0Var);
        sa7Var.a(ip0.class, ln0Var);
        cn0 cn0Var = cn0.a;
        sa7Var.a(lf3.class, cn0Var);
        sa7Var.a(kp0.class, cn0Var);
        en0 en0Var = en0.a;
        sa7Var.a(jf3.class, en0Var);
        sa7Var.a(lp0.class, en0Var);
        hn0 hn0Var = hn0.a;
        sa7Var.a(if3.class, hn0Var);
        sa7Var.a(pp0.class, hn0Var);
        in0 in0Var = in0.a;
        sa7Var.a(hf3.class, in0Var);
        sa7Var.a(rp0.class, in0Var);
        fn0 fn0Var = fn0.a;
        sa7Var.a(ff3.class, fn0Var);
        sa7Var.a(np0.class, fn0Var);
        rm0 rm0Var = rm0.a;
        sa7Var.a(ve3.class, rm0Var);
        sa7Var.a(to0.class, rm0Var);
        qm0 qm0Var = qm0.a;
        sa7Var.a(ue3.class, qm0Var);
        sa7Var.a(uo0.class, qm0Var);
        wm0 wm0Var = wm0.a;
        sa7Var.a(af3.class, wm0Var);
        sa7Var.a(yo0.class, wm0Var);
        xm0 xm0Var = xm0.a;
        sa7Var.a(ze3.class, xm0Var);
        sa7Var.a(ap0.class, xm0Var);
        gn0 gn0Var = gn0.a;
        sa7Var.a(gf3.class, gn0Var);
        sa7Var.a(op0.class, gn0Var);
        dn0 dn0Var = dn0.a;
        sa7Var.a(ef3.class, dn0Var);
        sa7Var.a(mp0.class, dn0Var);
        sm0 sm0Var = sm0.a;
        sa7Var.a(we3.class, sm0Var);
        sa7Var.a(vo0.class, sm0Var);
        jn0 jn0Var = jn0.a;
        sa7Var.a(kf3.class, jn0Var);
        sa7Var.a(tp0.class, jn0Var);
        kn0 kn0Var = kn0.a;
        sa7Var.a(mf3.class, kn0Var);
        sa7Var.a(vp0.class, kn0Var);
        mn0 mn0Var = mn0.a;
        sa7Var.a(nf3.class, mn0Var);
        sa7Var.a(wp0.class, mn0Var);
        pn0 pn0Var = pn0.a;
        sa7Var.a(qf3.class, pn0Var);
        sa7Var.a(aq0.class, pn0Var);
        nn0 nn0Var = nn0.a;
        sa7Var.a(pf3.class, nn0Var);
        sa7Var.a(yp0.class, nn0Var);
        on0 on0Var = on0.a;
        sa7Var.a(of3.class, on0Var);
        sa7Var.a(zp0.class, on0Var);
        um0 um0Var = um0.a;
        sa7Var.a(ye3.class, um0Var);
        sa7Var.a(wo0.class, um0Var);
        vm0 vm0Var = vm0.a;
        sa7Var.a(xe3.class, vm0Var);
        sa7Var.a(xo0.class, vm0Var);
        sa7Var.d = true;
        a = new ehd(sa7Var);
    }

    public static to0 a(JsonReader jsonReader) throws IOException {
        so0 so0Var = new so0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    so0Var.b(b(jsonReader, new z4((byte) 24)));
                    break;
                case "pid":
                    so0Var.d(jsonReader.nextInt());
                    break;
                case "pss":
                    so0Var.f(jsonReader.nextLong());
                    break;
                case "rss":
                    so0Var.h(jsonReader.nextLong());
                    break;
                case "timestamp":
                    so0Var.i(jsonReader.nextLong());
                    break;
                case "processName":
                    so0Var.e(jsonReader.nextString());
                    break;
                case "reasonCode":
                    so0Var.g(jsonReader.nextInt());
                    break;
                case "traceFile":
                    so0Var.j(jsonReader.nextString());
                    break;
                case "importance":
                    so0Var.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return so0Var.a();
    }

    public static List b(JsonReader jsonReader, xf3 xf3Var) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(xf3Var.a(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    public static vo0 c(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                strNextString = jsonReader.nextString();
                if (strNextString == null) {
                    vbd.s("Null key");
                    return null;
                }
            } else if (strNextName.equals("value")) {
                strNextString2 = jsonReader.nextString();
                if (strNextString2 == null) {
                    vbd.s("Null value");
                    return null;
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextString != null && strNextString2 != null) {
            return new vo0(strNextString, strNextString2);
        }
        StringBuilder sb = new StringBuilder();
        if (strNextString == null) {
            sb.append(" key");
        }
        if (strNextString2 == null) {
            sb.append(" value");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:117:0x01da  */
    /* JADX WARN: Code duplicated, block: B:133:0x0224  */
    /* JADX WARN: Code duplicated, block: B:234:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0128  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r23v1, types: [np0] */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /* JADX WARN: Type inference failed for: r24v1, types: [ve3] */
    /* JADX WARN: Type inference failed for: r24v2, types: [to0] */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r25v1, types: [af3] */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r26v1, types: [op0] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public static ip0 d(JsonReader jsonReader) throws IOException {
        byte b;
        ip0 ip0Var;
        ip0 ip0Var2;
        hp0 hp0Var = new hp0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            char c = 0;
            switch (strNextName) {
                case "device":
                    b = 0;
                    break;
                case "rollouts":
                    b = 1;
                    break;
                case "app":
                    b = 2;
                    break;
                case "log":
                    b = 3;
                    break;
                case "type":
                    b = 4;
                    break;
                case "timestamp":
                    b = 5;
                    break;
                default:
                    b = -1;
                    break;
            }
            byte b2 = 26;
            ip0 ip0Var3 = null;
            switch (b) {
                case 0:
                    up0 up0Var = new up0();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        switch (strNextName2) {
                            case "batteryLevel":
                                up0Var.a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case "batteryVelocity":
                                up0Var.b = jsonReader.nextInt();
                                up0Var.g = (byte) (up0Var.g | 1);
                                break;
                            case "orientation":
                                up0Var.d = jsonReader.nextInt();
                                up0Var.g = (byte) (up0Var.g | 4);
                                break;
                            case "diskUsed":
                                up0Var.f = jsonReader.nextLong();
                                up0Var.g = (byte) (up0Var.g | 16);
                                break;
                            case "ramUsed":
                                up0Var.e = jsonReader.nextLong();
                                up0Var.g = (byte) (up0Var.g | 8);
                                break;
                            case "proximityOn":
                                up0Var.c = jsonReader.nextBoolean();
                                up0Var.g = (byte) (up0Var.g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    hp0Var.d = up0Var.a();
                    break;
                case 1:
                    vjk vjkVar = new vjk(c);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        if (strNextName3.equals("assignments")) {
                            vjkVar.C(b(jsonReader, new z4(b2)));
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    hp0Var.f = vjkVar.k();
                    break;
                case 2:
                    jsonReader.beginObject();
                    boolean z = false;
                    int iNextInt = 0;
                    lp0 lp0Var = null;
                    List listUnmodifiableList = null;
                    List listUnmodifiableList2 = null;
                    Boolean boolValueOf = null;
                    tp0 tp0VarG = null;
                    List listUnmodifiableList3 = null;
                    while (jsonReader.hasNext()) {
                        String strNextName4 = jsonReader.nextName();
                        strNextName4.getClass();
                        switch (strNextName4) {
                            case "appProcessDetails":
                                ip0Var = ip0Var3;
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(g(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList3 = Collections.unmodifiableList(arrayList);
                                ip0Var3 = ip0Var;
                                break;
                            case "background":
                                ip0Var = ip0Var3;
                                boolValueOf = Boolean.valueOf(jsonReader.nextBoolean());
                                ip0Var3 = ip0Var;
                                break;
                            case "execution":
                                jsonReader.beginObject();
                                ip0 ip0Var4 = ip0Var3;
                                ip0 ip0Var5 = ip0Var4;
                                ip0 ip0Var6 = ip0Var5;
                                ip0 ip0Var7 = ip0Var6;
                                ip0 ip0Var8 = ip0Var7;
                                ?? r27 = ip0Var8;
                                ?? B = ip0Var4;
                                ?? E = ip0Var5;
                                ?? A = ip0Var6;
                                ?? H = ip0Var7;
                                ?? op0Var = ip0Var8;
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "appExitInfo":
                                            ip0Var2 = ip0Var3;
                                            A = a(jsonReader);
                                            ip0Var3 = ip0Var2;
                                            B = B;
                                            E = E;
                                            A = A;
                                            H = H;
                                            op0Var = op0Var;
                                            r27 = r27;
                                            break;
                                        case "threads":
                                            ip0Var2 = ip0Var3;
                                            B = b(jsonReader, new fn2((byte) 26));
                                            ip0Var3 = ip0Var2;
                                            B = B;
                                            E = E;
                                            A = A;
                                            H = H;
                                            op0Var = op0Var;
                                            r27 = r27;
                                            break;
                                        case "signal":
                                            jsonReader.beginObject();
                                            long jNextLong = 0;
                                            byte b3 = 0;
                                            ip0 ip0Var9 = ip0Var3;
                                            ?? NextString = ip0Var9;
                                            ?? NextString2 = ip0Var9;
                                            while (jsonReader.hasNext()) {
                                                String strNextName6 = jsonReader.nextName();
                                                strNextName6.getClass();
                                                ip0 ip0Var10 = ip0Var3;
                                                switch (strNextName6) {
                                                    case "address":
                                                        b3 = (byte) (b3 | 1);
                                                        jNextLong = jsonReader.nextLong();
                                                        break;
                                                    case "code":
                                                        NextString = jsonReader.nextString();
                                                        if (NextString == 0) {
                                                            vbd.s("Null code");
                                                            return ip0Var10;
                                                        }
                                                        break;
                                                        break;
                                                    case "name":
                                                        NextString2 = jsonReader.nextString();
                                                        if (NextString2 == 0) {
                                                            vbd.s("Null name");
                                                            return ip0Var10;
                                                        }
                                                        break;
                                                        break;
                                                    default:
                                                        jsonReader.skipValue();
                                                        break;
                                                }
                                                ip0Var3 = ip0Var10;
                                                NextString2 = NextString2;
                                                NextString = NextString;
                                            }
                                            ip0Var2 = ip0Var3;
                                            jsonReader.endObject();
                                            if (b3 == 1 && NextString2 != 0 && NextString != 0) {
                                                op0Var = new op0(jNextLong, NextString2, NextString);
                                                ip0Var3 = ip0Var2;
                                                B = B;
                                                E = E;
                                                A = A;
                                                H = H;
                                                op0Var = op0Var;
                                                r27 = r27;
                                                break;
                                            } else {
                                                StringBuilder sb = new StringBuilder();
                                                if (NextString2 == 0) {
                                                    sb.append(" name");
                                                }
                                                if (NextString == 0) {
                                                    sb.append(" code");
                                                }
                                                if ((b3 & 1) == 0) {
                                                    sb.append(" address");
                                                }
                                                ds.r(tb2.o("Missing required properties:", sb));
                                                return ip0Var2;
                                            }
                                            break;
                                        case "binaries":
                                            List listB = b(jsonReader, new fn2((byte) 27));
                                            E = E;
                                            H = H;
                                            r27 = listB;
                                            if (listB == null) {
                                                vbd.s("Null binaries");
                                                return ip0Var3;
                                            }
                                            ip0Var2 = ip0Var3;
                                            ip0Var3 = ip0Var2;
                                            B = B;
                                            E = E;
                                            A = A;
                                            H = H;
                                            op0Var = op0Var;
                                            r27 = r27;
                                            break;
                                        case "profilingManagerInfo":
                                            E = E;
                                            H = h(jsonReader);
                                            r27 = r27;
                                            ip0Var2 = ip0Var3;
                                            ip0Var3 = ip0Var2;
                                            B = B;
                                            E = E;
                                            A = A;
                                            H = H;
                                            op0Var = op0Var;
                                            r27 = r27;
                                            break;
                                        case "exception":
                                            E = e(jsonReader);
                                            H = H;
                                            r27 = r27;
                                            ip0Var2 = ip0Var3;
                                            ip0Var3 = ip0Var2;
                                            B = B;
                                            E = E;
                                            A = A;
                                            H = H;
                                            op0Var = op0Var;
                                            r27 = r27;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            E = E;
                                            H = H;
                                            r27 = r27;
                                            ip0Var2 = ip0Var3;
                                            ip0Var3 = ip0Var2;
                                            B = B;
                                            E = E;
                                            A = A;
                                            H = H;
                                            op0Var = op0Var;
                                            r27 = r27;
                                            break;
                                    }
                                }
                                ip0Var = ip0Var3;
                                jsonReader.endObject();
                                if (op0Var != 0 && r27 != 0) {
                                    lp0Var = new lp0(B, E, A, H, op0Var, r27);
                                    ip0Var3 = ip0Var;
                                    break;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    if (op0Var == 0) {
                                        sb2.append(" signal");
                                    }
                                    if (r27 == 0) {
                                        sb2.append(" binaries");
                                    }
                                    ds.r(tb2.o("Missing required properties:", sb2));
                                    return ip0Var;
                                }
                                break;
                            case "internalKeys":
                                ArrayList arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList2.add(c(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
                                ip0Var = ip0Var3;
                                ip0Var3 = ip0Var;
                                break;
                            case "customAttributes":
                                ArrayList arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList3.add(c(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList = Collections.unmodifiableList(arrayList3);
                                ip0Var = ip0Var3;
                                ip0Var3 = ip0Var;
                                break;
                            case "uiOrientation":
                                iNextInt = jsonReader.nextInt();
                                z = true;
                                ip0Var = ip0Var3;
                                ip0Var3 = ip0Var;
                                break;
                            case "currentProcessDetails":
                                tp0VarG = g(jsonReader);
                                ip0Var = ip0Var3;
                                ip0Var3 = ip0Var;
                                break;
                            default:
                                jsonReader.skipValue();
                                ip0Var = ip0Var3;
                                ip0Var3 = ip0Var;
                                break;
                        }
                    }
                    ip0 ip0Var11 = ip0Var3;
                    jsonReader.endObject();
                    if (!z || lp0Var == null) {
                        StringBuilder sb3 = new StringBuilder();
                        if (lp0Var == null) {
                            sb3.append(" execution");
                        }
                        if (!z) {
                            sb3.append(" uiOrientation");
                        }
                        ds.r(tb2.o("Missing required properties:", sb3));
                        return ip0Var11;
                    }
                    hp0Var.c = new kp0(lp0Var, listUnmodifiableList, listUnmodifiableList2, boolValueOf, tp0VarG, listUnmodifiableList3, iNextInt);
                    break;
                case 3:
                    jsonReader.beginObject();
                    String strNextString = null;
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("content")) {
                            strNextString = jsonReader.nextString();
                            if (strNextString == null) {
                                vbd.s("Null content");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (strNextString == null) {
                        ds.r("Missing required properties: content");
                        return null;
                    }
                    hp0Var.e = new wp0(strNextString);
                    break;
                    break;
                case 4:
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        vbd.s("Null type");
                        return null;
                    }
                    hp0Var.b = strNextString2;
                    break;
                    break;
                case 5:
                    hp0Var.a = jsonReader.nextLong();
                    hp0Var.g = (byte) (hp0Var.g | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return hp0Var.a();
    }

    public static np0 e(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        byte b = 0;
        int iNextInt = 0;
        String strNextString = null;
        String strNextString2 = null;
        List listB = null;
        np0 np0VarE = null;
        while (true) {
            if (!jsonReader.hasNext()) {
                jsonReader.endObject();
                if (b == 1 && strNextString != null && listB != null) {
                    return new np0(strNextString, strNextString2, listB, np0VarE, iNextInt);
                }
                StringBuilder sb = new StringBuilder();
                if (strNextString == null) {
                    sb.append(" type");
                }
                if (listB == null) {
                    sb.append(" frames");
                }
                if ((b & 1) == 0) {
                    sb.append(" overflowCount");
                }
                ds.r(tb2.o("Missing required properties:", sb));
                return null;
            }
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    listB = b(jsonReader, new fn2((byte) 28));
                    if (listB != null) {
                        break;
                    } else {
                        vbd.s("Null frames");
                        return null;
                    }
                    break;
                case "reason":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "type":
                    strNextString = jsonReader.nextString();
                    if (strNextString != null) {
                        break;
                    } else {
                        vbd.s("Null type");
                        return null;
                    }
                    break;
                case "causedBy":
                    np0VarE = e(jsonReader);
                    break;
                case "overflowCount":
                    iNextInt = jsonReader.nextInt();
                    b = (byte) (b | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
    }

    public static rp0 f(JsonReader jsonReader) throws IOException {
        qp0 qp0Var = new qp0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    qp0Var.d = jsonReader.nextLong();
                    qp0Var.f = (byte) (qp0Var.f | 2);
                    break;
                case "symbol":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        vbd.s("Null symbol");
                        return null;
                    }
                    qp0Var.b = strNextString;
                    break;
                    break;
                case "pc":
                    qp0Var.a = jsonReader.nextLong();
                    qp0Var.f = (byte) (qp0Var.f | 1);
                    break;
                case "file":
                    qp0Var.c = jsonReader.nextString();
                    break;
                case "importance":
                    qp0Var.e = jsonReader.nextInt();
                    qp0Var.f = (byte) (qp0Var.f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return qp0Var.a();
    }

    public static tp0 g(JsonReader jsonReader) throws IOException {
        sp0 sp0Var = new sp0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    sp0Var.b = jsonReader.nextInt();
                    sp0Var.e = (byte) (sp0Var.e | 1);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        vbd.s("Null processName");
                        return null;
                    }
                    sp0Var.a = strNextString;
                    break;
                    break;
                case "defaultProcess":
                    sp0Var.d = jsonReader.nextBoolean();
                    sp0Var.e = (byte) (sp0Var.e | 4);
                    break;
                case "importance":
                    sp0Var.c = jsonReader.nextInt();
                    sp0Var.e = (byte) (sp0Var.e | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return sp0Var.a();
    }

    public static yo0 h(JsonReader jsonReader) throws IOException {
        ztk ztkVar = new ztk((byte) 8, false);
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("profilingTrigger")) {
                zo0 zo0Var = new zo0();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    switch (strNextName2) {
                        case "trigger":
                            zo0Var.c(jsonReader.nextInt());
                            break;
                        case "wasHeapDumpGenerated":
                            zo0Var.d(jsonReader.nextBoolean());
                            break;
                        case "isHeapDumpCollectionEnabled":
                            zo0Var.b(jsonReader.nextBoolean());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                ztkVar.G(zo0Var.a());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return ztkVar.o();
    }

    public static qo0 i(JsonReader jsonReader) throws IOException {
        Charset charset = vf3.a;
        po0 po0Var = new po0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            boolean z = false;
            byte b = 4;
            switch (strNextName) {
                case "ndkPayload":
                    oj8 oj8Var = new oj8(b, z);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("files")) {
                            oj8Var.H0(b(jsonReader, new z4((byte) 25)));
                        } else if (strNextName2.equals("orgId")) {
                            oj8Var.J0(jsonReader.nextString());
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    po0Var.k = oj8Var.f0();
                    break;
                case "sdkVersion":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        vbd.s("Null sdkVersion");
                        return null;
                    }
                    po0Var.a = strNextString;
                    break;
                    break;
                case "appQualitySessionId":
                    po0Var.g = jsonReader.nextString();
                    break;
                case "appExitInfo":
                    po0Var.l = a(jsonReader);
                    break;
                case "buildVersion":
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        vbd.s("Null buildVersion");
                        return null;
                    }
                    po0Var.h = strNextString2;
                    break;
                    break;
                case "firebaseAuthenticationToken":
                    po0Var.f = jsonReader.nextString();
                    break;
                case "gmpAppId":
                    String strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        vbd.s("Null gmpAppId");
                        return null;
                    }
                    po0Var.b = strNextString3;
                    break;
                    break;
                case "installationUuid":
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        vbd.s("Null installationUuid");
                        return null;
                    }
                    po0Var.d = strNextString4;
                    break;
                    break;
                case "firebaseInstallationId":
                    po0Var.e = jsonReader.nextString();
                    break;
                case "platform":
                    po0Var.c = jsonReader.nextInt();
                    po0Var.m = (byte) (po0Var.m | 1);
                    break;
                case "displayVersion":
                    String strNextString5 = jsonReader.nextString();
                    if (strNextString5 == null) {
                        vbd.s("Null displayVersion");
                        return null;
                    }
                    po0Var.i = strNextString5;
                    break;
                    break;
                case "session":
                    bp0 bp0Var = new bp0();
                    bp0Var.f = false;
                    bp0Var.m = (byte) (bp0Var.m | 2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        switch (strNextName3) {
                            case "startedAt":
                                bp0Var.d = jsonReader.nextLong();
                                bp0Var.m = (byte) (bp0Var.m | 1);
                                break;
                            case "appQualitySessionId":
                                bp0Var.c = jsonReader.nextString();
                                break;
                            case "identifier":
                                bp0Var.b = new String(Base64.decode(jsonReader.nextString(), 2), vf3.a);
                                break;
                            case "endedAt":
                                bp0Var.e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case "device":
                                fp0 fp0Var = new fp0();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName4 = jsonReader.nextName();
                                    strNextName4.getClass();
                                    switch (strNextName4) {
                                        case "simulator":
                                            fp0Var.f = jsonReader.nextBoolean();
                                            fp0Var.j = (byte) (fp0Var.j | 16);
                                            break;
                                        case "manufacturer":
                                            String strNextString6 = jsonReader.nextString();
                                            if (strNextString6 == null) {
                                                vbd.s("Null manufacturer");
                                                return null;
                                            }
                                            fp0Var.h = strNextString6;
                                            break;
                                            break;
                                        case "ram":
                                            fp0Var.d = jsonReader.nextLong();
                                            fp0Var.j = (byte) (fp0Var.j | 4);
                                            break;
                                        case "arch":
                                            fp0Var.a = jsonReader.nextInt();
                                            fp0Var.j = (byte) (fp0Var.j | 1);
                                            break;
                                        case "diskSpace":
                                            fp0Var.e = jsonReader.nextLong();
                                            fp0Var.j = (byte) (fp0Var.j | 8);
                                            break;
                                        case "cores":
                                            fp0Var.c = jsonReader.nextInt();
                                            fp0Var.j = (byte) (fp0Var.j | 2);
                                            break;
                                        case "model":
                                            String strNextString7 = jsonReader.nextString();
                                            if (strNextString7 == null) {
                                                vbd.s("Null model");
                                                return null;
                                            }
                                            fp0Var.b = strNextString7;
                                            break;
                                            break;
                                        case "state":
                                            fp0Var.g = jsonReader.nextInt();
                                            fp0Var.j = (byte) (fp0Var.j | 32);
                                            break;
                                        case "modelClass":
                                            String strNextString8 = jsonReader.nextString();
                                            if (strNextString8 == null) {
                                                vbd.s("Null modelClass");
                                                return null;
                                            }
                                            fp0Var.i = strNextString8;
                                            break;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                bp0Var.j = fp0Var.a();
                                break;
                            case "events":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(d(jsonReader));
                                }
                                jsonReader.endArray();
                                bp0Var.k = Collections.unmodifiableList(arrayList);
                                break;
                            case "os":
                                bq0 bq0Var = new bq0();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "buildVersion":
                                            String strNextString9 = jsonReader.nextString();
                                            if (strNextString9 == null) {
                                                vbd.s("Null buildVersion");
                                                return null;
                                            }
                                            bq0Var.c = strNextString9;
                                            break;
                                            break;
                                        case "jailbroken":
                                            bq0Var.d = jsonReader.nextBoolean();
                                            bq0Var.e = (byte) (bq0Var.e | 2);
                                            break;
                                        case "version":
                                            String strNextString10 = jsonReader.nextString();
                                            if (strNextString10 == null) {
                                                vbd.s("Null version");
                                                return null;
                                            }
                                            bq0Var.b = strNextString10;
                                            break;
                                            break;
                                        case "platform":
                                            bq0Var.a = jsonReader.nextInt();
                                            bq0Var.e = (byte) (bq0Var.e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                bp0Var.i = bq0Var.a();
                                break;
                            case "app":
                                jsonReader.beginObject();
                                String strNextString11 = null;
                                String strNextString12 = null;
                                String strNextString13 = null;
                                String strNextString14 = null;
                                String strNextString15 = null;
                                String strNextString16 = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName6 = jsonReader.nextName();
                                    strNextName6.getClass();
                                    switch (strNextName6) {
                                        case "identifier":
                                            strNextString16 = jsonReader.nextString();
                                            if (strNextString16 != null) {
                                                break;
                                            } else {
                                                vbd.s("Null identifier");
                                                return null;
                                            }
                                            break;
                                        case "developmentPlatform":
                                            strNextString14 = jsonReader.nextString();
                                            break;
                                        case "developmentPlatformVersion":
                                            strNextString15 = jsonReader.nextString();
                                            break;
                                        case "version":
                                            strNextString11 = jsonReader.nextString();
                                            if (strNextString11 != null) {
                                                break;
                                            } else {
                                                vbd.s("Null version");
                                                return null;
                                            }
                                            break;
                                        case "installationUuid":
                                            strNextString13 = jsonReader.nextString();
                                            break;
                                        case "displayVersion":
                                            strNextString12 = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString16 != null && strNextString11 != null) {
                                    bp0Var.g = new dp0(strNextString16, strNextString11, strNextString12, strNextString13, strNextString14, strNextString15);
                                    break;
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    if (strNextString16 == null) {
                                        sb.append(" identifier");
                                    }
                                    if (strNextString11 == null) {
                                        sb.append(" version");
                                    }
                                    ds.r(tb2.o("Missing required properties:", sb));
                                    return null;
                                }
                                break;
                            case "user":
                                jsonReader.beginObject();
                                String strNextString17 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("identifier")) {
                                        strNextString17 = jsonReader.nextString();
                                        if (strNextString17 == null) {
                                            vbd.s("Null identifier");
                                            return null;
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString17 == null) {
                                    ds.r("Missing required properties: identifier");
                                    return null;
                                }
                                bp0Var.h = new dq0(strNextString17);
                                break;
                                break;
                            case "generator":
                                String strNextString18 = jsonReader.nextString();
                                if (strNextString18 == null) {
                                    vbd.s("Null generator");
                                    return null;
                                }
                                bp0Var.a = strNextString18;
                                break;
                                break;
                            case "crashed":
                                bp0Var.f = jsonReader.nextBoolean();
                                bp0Var.m = (byte) (bp0Var.m | 2);
                                break;
                            case "generatorType":
                                bp0Var.l = jsonReader.nextInt();
                                bp0Var.m = (byte) (bp0Var.m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    po0Var.j = bp0Var.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return po0Var.a();
    }

    public static qo0 j(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                qo0 qo0VarI = i(jsonReader);
                jsonReader.close();
                return qo0VarI;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }
}
