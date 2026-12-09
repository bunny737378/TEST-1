package defpackage;

import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import com.cinopsys.movieshows.R;
import com.google.firebase.perf.config.RemoteConfigManager;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class bg2 implements xb3, u73, oge, kgc, p0j, cb5, rjb, j4g, oqe, did {
    public final /* synthetic */ byte q;

    public /* synthetic */ bg2(byte b) {
        this.q = b;
    }

    public static String h() {
        UUID uuidRandomUUID = UUID.randomUUID();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[17]);
        byteBufferWrap.putLong(uuidRandomUUID.getMostSignificantBits());
        byteBufferWrap.putLong(uuidRandomUUID.getLeastSignificantBits());
        byte[] bArrArray = byteBufferWrap.array();
        byte b = bArrArray[0];
        bArrArray[16] = b;
        bArrArray[0] = (byte) ((15 & b) | 112);
        return new String(Base64.encode(bArrArray, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static mce j(evg evgVar) {
        return new mce(System.currentTimeMillis() + 3600000, new xb0(8), new kce(true, false, false), 10.0d, 1.2d, 60, new dx6(false));
    }

    public static e77 l(gs4 gs4Var) {
        w9e w9eVar = new w9e((byte) 13);
        i2f i2fVar = i2f.h;
        gs4Var.getClass();
        int i = h2f.a[gs4Var.ordinal()];
        if (i == 1) {
            return i2fVar;
        }
        if (i != 2) {
            qp3.c();
            return null;
        }
        if (ry1.C()) {
            return new j2f(new ztk(w9eVar));
        }
        Log.e("[Purchases] - ERROR", "Tink is restricted to FIPS mode, so the signature verifier cannot be created. Disabling signature verification.");
        return i2fVar;
    }

    public static p6b m(String str) {
        str.getClass();
        xt1 xt1Var = c.a;
        dp1 dp1Var = new dp1();
        dp1Var.p0(str);
        return c.d(dp1Var, false);
    }

    public static p6b o(File file) {
        String str = p6b.t;
        String string = file.toString();
        string.getClass();
        return m(string);
    }

    public static cg2 q(String str) {
        cg2 cg2Var = new cg2(str);
        cg2.d.put(str, cg2Var);
        return cg2Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static t25 r(d0i d0iVar) {
        zwh zwhVarA;
        yyh yyhVar;
        yyh yyhVar2;
        bzh bzhVar;
        h3i h3iVarE;
        p8i p8iVarG;
        yyh yyhVar3;
        yyh yyhVar4;
        bzh bzhVar2;
        hai haiVarH;
        l1i l1iVarD;
        d0iVar.getClass();
        String strI = d0iVar.i();
        if (strI == null) {
            return null;
        }
        switch (strI.hashCode()) {
            case -1544438277:
                if (!strI.equals("episode") || (zwhVarA = d0iVar.a()) == null) {
                    return null;
                }
                int i = zwhVarA.b;
                yyh yyhVar5 = zwhVarA.f;
                hai haiVarH2 = d0iVar.h();
                wh9 wh9Var = wh9.w;
                String strValueOf = String.valueOf(yyhVar5.a);
                String strC = zwhVarA.d;
                if (strC == null) {
                    strC = bjb.C(i, "Episode ");
                }
                Integer num = haiVarH2 != null ? haiVarH2.b : null;
                String strB = (haiVarH2 == null || (bzhVar = haiVarH2.u) == null) ? null : bzhVar.b();
                String str = zwhVarA.g;
                if (str == null) {
                    str = haiVarH2 != null ? haiVarH2.e : null;
                }
                return new t25(wh9Var, strValueOf, strC, num, strB, str, zwhVarA.i, zwhVarA.l, null, yyhVar5.c, yyhVar5.d, yyhVar5.b, yyhVar5.e, Integer.valueOf(zwhVarA.a), Integer.valueOf(i), (haiVarH2 == null || (yyhVar2 = haiVarH2.c) == null) ? null : String.valueOf(yyhVar2.a), (haiVarH2 == null || (yyhVar = haiVarH2.c) == null) ? null : yyhVar.d, haiVarH2 != null ? haiVarH2.a : null, 256);
            case -991716523:
                if (!strI.equals("person") || (h3iVarE = d0iVar.e()) == null) {
                    return null;
                }
                wh9 wh9Var2 = wh9.z;
                String strValueOf2 = String.valueOf(h3iVarE.g().a);
                String strJ = h3iVarE.j();
                k3i k3iVarH = h3iVarE.h();
                return new t25(wh9Var2, strValueOf2, strJ, null, k3iVarH != null ? k3iVarH.b() : null, null, null, null, null, h3iVarE.g().c, h3iVarE.g().d, h3iVarE.g().b, null, null, null, null, null, null, 258304);
            case -906335517:
                if (!strI.equals("season") || (p8iVarG = d0iVar.g()) == null) {
                    return null;
                }
                hai haiVarH3 = d0iVar.h();
                wh9 wh9Var3 = wh9.v;
                String strValueOf3 = String.valueOf(p8iVarG.e().a);
                String strJ2 = p8iVarG.j();
                if (strJ2 == null) {
                    strJ2 = bjb.C(p8iVarG.g(), "Season ");
                }
                Integer num2 = haiVarH3 != null ? haiVarH3.b : null;
                String strB2 = (haiVarH3 == null || (bzhVar2 = haiVarH3.u) == null) ? null : bzhVar2.b();
                String strH = p8iVarG.h();
                if (strH == null) {
                    strH = haiVarH3 != null ? haiVarH3.e : null;
                }
                return new t25(wh9Var3, strValueOf3, strJ2, num2, strB2, strH, p8iVarG.i(), p8iVarG.d(), null, p8iVarG.e().c, p8iVarG.e().d, p8iVarG.e().b, p8iVarG.e().e, Integer.valueOf(p8iVarG.g()), null, (haiVarH3 == null || (yyhVar4 = haiVarH3.c) == null) ? null : String.valueOf(yyhVar4.a), (haiVarH3 == null || (yyhVar3 = haiVarH3.c) == null) ? null : yyhVar3.d, haiVarH3 != null ? haiVarH3.a : null, 16640);
            case 3529469:
                if (!strI.equals("show") || (haiVarH = d0iVar.h()) == null) {
                    return null;
                }
                yyh yyhVar6 = haiVarH.c;
                wh9 wh9Var4 = wh9.u;
                String strValueOf4 = String.valueOf(yyhVar6.a);
                String str2 = haiVarH.a;
                Integer num3 = haiVarH.b;
                bzh bzhVar3 = haiVarH.u;
                return new t25(wh9Var4, strValueOf4, str2, num3, bzhVar3 != null ? bzhVar3.b() : null, haiVarH.e, haiVarH.k, haiVarH.w, null, yyhVar6.c, yyhVar6.d, yyhVar6.b, yyhVar6.e, null, null, null, null, null, 254208);
            case 104087344:
                if (!strI.equals("movie") || (l1iVarD = d0iVar.d()) == null) {
                    return null;
                }
                yyh yyhVar7 = l1iVarD.c;
                wh9 wh9Var5 = wh9.t;
                String strValueOf5 = String.valueOf(yyhVar7.a);
                String str3 = l1iVarD.a;
                Integer num4 = l1iVarD.b;
                bzh bzhVar4 = l1iVarD.u;
                String strB3 = bzhVar4 != null ? bzhVar4.b() : null;
                String str4 = l1iVarD.e;
                Double d = l1iVarD.k;
                String str5 = l1iVarD.w;
                Integer num5 = l1iVarD.f;
                return new t25(wh9Var5, strValueOf5, str3, num4, strB3, str4, d, str5, (num5 == null || num5.intValue() <= 0) ? null : num5, yyhVar7.c, yyhVar7.d, yyhVar7.b, null, null, null, null, null, null, 258048);
            default:
                return null;
        }
    }

    @Override // defpackage.u73
    public final long b(long j, long j2) {
        switch (this.q) {
            case 2:
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
            default:
                if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
                    return 4575657222473777152L;
                }
                float fE = qgl.E(j, j2);
                return (((long) Float.floatToRawIntBits(fE)) << 32) | (((long) Float.floatToRawIntBits(fE)) & 4294967295L);
        }
    }

    @Override // defpackage.oqe
    public final rg5 c(ueg uegVar) {
        return new tya(uegVar, (byte) 1);
    }

    @Override // defpackage.cb5
    public final String d() {
        return null;
    }

    @Override // defpackage.oge
    public final mce e(evg evgVar, JSONObject jSONObject) {
        return j(evgVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        if (r7 == r5) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [wd5] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.wd5 r8, defpackage.la3 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.k37
            if (r0 == 0) goto L13
            r0 = r9
            k37 r0 = (defpackage.k37) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            k37 r0 = new k37
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r7 = r0.w
            int r9 = r0.y
            java.lang.String r1 = "FirebaseSessions"
            r2 = 2
            r3 = 1
            java.lang.String r4 = ""
            jc3 r5 = defpackage.jc3.q
            if (r9 == 0) goto L41
            if (r9 == r3) goto L39
            if (r9 != r2) goto L32
            java.lang.Object r8 = r0.v
            java.lang.String r8 = (java.lang.String) r8
            defpackage.d26.N(r7)     // Catch: java.lang.Exception -> L8d
            goto L87
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L39:
            java.lang.Object r8 = r0.v
            wd5 r8 = (defpackage.wd5) r8
            defpackage.d26.N(r7)     // Catch: java.lang.Exception -> L6b
            goto L5b
        L41:
            defpackage.d26.N(r7)
            r7 = r8
            vd5 r7 = (defpackage.vd5) r7     // Catch: java.lang.Exception -> L6b
            nfl r8 = r7.e()     // Catch: java.lang.Exception -> L6b
            r8.getClass()     // Catch: java.lang.Exception -> L66
            r0.v = r7     // Catch: java.lang.Exception -> L66
            r0.y = r3     // Catch: java.lang.Exception -> L66
            java.lang.Object r8 = defpackage.v7h.K(r8, r0)     // Catch: java.lang.Exception -> L66
            if (r8 == r5) goto L86
            r6 = r8
            r8 = r7
            r7 = r6
        L5b:
            rq0 r7 = (defpackage.rq0) r7     // Catch: java.lang.Exception -> L6b
            java.lang.String r7 = r7.a     // Catch: java.lang.Exception -> L6b
            r7.getClass()     // Catch: java.lang.Exception -> L6b
            r6 = r8
            r8 = r7
            r7 = r6
            goto L73
        L66:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
            goto L6c
        L6b:
            r7 = move-exception
        L6c:
            java.lang.String r9 = "Error getting authentication token."
            android.util.Log.w(r1, r9, r7)
            r7 = r8
            r8 = r4
        L73:
            vd5 r7 = (defpackage.vd5) r7     // Catch: java.lang.Exception -> L8d
            nfl r7 = r7.c()     // Catch: java.lang.Exception -> L8d
            r7.getClass()     // Catch: java.lang.Exception -> L8d
            r0.v = r8     // Catch: java.lang.Exception -> L8d
            r0.y = r2     // Catch: java.lang.Exception -> L8d
            java.lang.Object r7 = defpackage.v7h.K(r7, r0)     // Catch: java.lang.Exception -> L8d
            if (r7 != r5) goto L87
        L86:
            return r5
        L87:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L8d
            if (r7 == 0) goto L93
            r4 = r7
            goto L93
        L8d:
            r7 = move-exception
            java.lang.String r9 = "Error getting Firebase installation id ."
            android.util.Log.w(r1, r9, r7)
        L93:
            l37 r7 = new l37
            r7.<init>(r4, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg2.g(wd5, la3):java.lang.Object");
    }

    @Override // defpackage.kgc
    public final Object get() {
        RemoteConfigManager remoteConfigManager = RemoteConfigManager.getInstance();
        s06.r(remoteConfigManager);
        return remoteConfigManager;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    @Override // defpackage.j4g
    public final StackTraceElement[] i(StackTraceElement[] stackTraceElementArr) {
        int i;
        HashMap map = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            Integer num = (Integer) map.get(stackTraceElement);
            if (num == null) {
                stackTraceElementArr2[i3] = stackTraceElementArr[i2];
                i3++;
                i4 = 1;
                i = i2;
                break;
                break;
            }
            int iIntValue = num.intValue();
            int i5 = i2 - iIntValue;
            if (i2 + i5 > stackTraceElementArr.length) {
                stackTraceElementArr2[i3] = stackTraceElementArr[i2];
                i3++;
                i4 = 1;
                i = i2;
                break;
                break;
            }
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    int iIntValue2 = i2 - num.intValue();
                    if (i4 < 10) {
                        System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr2, i3, iIntValue2);
                        i3 += iIntValue2;
                        i4++;
                    }
                    i = (iIntValue2 - 1) + i2;
                    break;
                }
                if (!stackTraceElementArr[iIntValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                    stackTraceElementArr2[i3] = stackTraceElementArr[i2];
                    i3++;
                    i4 = 1;
                    i = i2;
                    break;
                }
                i6++;
            }
            map.put(stackTraceElement, Integer.valueOf(i2));
            i2 = i + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i3];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i3);
        return i3 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }

    public final synchronized cg2 k(String str) {
        cg2 cg2Var;
        String strConcat;
        str.getClass();
        LinkedHashMap linkedHashMap = cg2.d;
        cg2Var = (cg2) linkedHashMap.get(str);
        if (cg2Var == null) {
            if (edg.E0(str, "TLS_", false)) {
                strConcat = "SSL_".concat(str.substring(4));
            } else {
                strConcat = edg.E0(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str;
            }
            cg2Var = (cg2) linkedHashMap.get(strConcat);
            if (cg2Var == null) {
                cg2Var = new cg2(str);
            }
            linkedHashMap.put(str, cg2Var);
        }
        return cg2Var;
    }

    @Override // defpackage.p0j
    public final int n() {
        return R.id.view_tree_navigation_event_dispatcher_owner;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:31|17|18) */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        r3 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r3 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        r2.v = r9;
        r2.w = r10;
        r2.z = 1;
        r0 = defpackage.bf3.p(r10, r2);
        r3 = defpackage.jc3.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0071, code lost:
    
        if (r0 == r3) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        throw r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0071 -> B:27:0x0074). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(java.io.FileOutputStream r10, defpackage.ja3 r11) throws java.io.IOException {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.u1a
            if (r0 == 0) goto L13
            r0 = r11
            u1a r0 = (defpackage.u1a) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            u1a r0 = new u1a
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r9 = r0.x
            int r11 = r0.z
            r1 = 1
            if (r11 == 0) goto L32
            if (r11 != r1) goto L2b
            long r10 = r0.w
            java.io.FileOutputStream r2 = r0.v
            defpackage.d26.N(r9)
            r9 = r2
            r2 = r0
            goto L74
        L2b:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            r9 = 0
            return r9
        L32:
            defpackage.d26.N(r9)
            r2 = 10
            r9 = r10
            r10 = r2
            r2 = r0
        L3a:
            r3 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r0 > 0) goto L77
            java.nio.channels.FileChannel r3 = r9.getChannel()     // Catch: java.io.IOException -> L55
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r8 = 0
            r4 = 0
            java.nio.channels.FileLock r0 = r3.lock(r4, r6, r8)     // Catch: java.io.IOException -> L55
            r0.getClass()     // Catch: java.io.IOException -> L55
            return r0
        L55:
            r0 = move-exception
            java.lang.String r3 = r0.getMessage()
            if (r3 == 0) goto L76
            java.lang.String r4 = "Resource deadlock would occur"
            r5 = 0
            boolean r3 = defpackage.xcg.K0(r3, r4, r5)
            if (r3 != r1) goto L76
            r2.v = r9
            r2.w = r10
            r2.z = r1
            java.lang.Object r0 = defpackage.bf3.p(r10, r2)
            jc3 r3 = defpackage.jc3.q
            if (r0 != r3) goto L74
            return r3
        L74:
            long r10 = r10 << r1
            goto L3a
        L76:
            throw r0
        L77:
            java.nio.channels.FileChannel r3 = r9.getChannel()
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r8 = 0
            r4 = 0
            java.nio.channels.FileLock r9 = r3.lock(r4, r6, r8)
            r9.getClass()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg2.p(java.io.FileOutputStream, ja3):java.lang.Object");
    }

    public final String toString() {
        switch (this.q) {
            case 1:
                return "CompositionErrorContext";
            case 26:
                int iHashCode = hashCode();
                jn4.y(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return bjb.q("CreationExtras.Key@", string, "<", r1d.a(Bundle.class).d(), ">");
            case 28:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ bg2(Object obj, byte b) {
        this.q = b;
    }

    @Override // defpackage.cb5
    public final void a() {
    }

    @Override // defpackage.cb5
    public final void f(String str, long j) {
    }
}
