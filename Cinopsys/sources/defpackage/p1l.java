package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.ext.SdkExtensions;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class p1l extends bzk {
    public final long A;
    public final long B;
    public List C;
    public String D;
    public final String E;
    public int F;
    public String G;
    public String H;
    public long I;
    public String J;
    public String u;
    public String v;
    public int w;
    public String x;
    public String y;
    public long z;

    public p1l(f4l f4lVar, long j, long j2, String str) {
        super(f4lVar);
        this.I = 0L;
        this.J = null;
        this.A = j;
        this.B = j2;
        this.E = str;
    }

    @Override // defpackage.bzk
    public final boolean c0() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02df  */
    /* JADX WARN: Code duplicated, block: B:114:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0274 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
    /* JADX WARN: Code duplicated, block: B:37:0x010c  */
    /* JADX WARN: Code duplicated, block: B:39:0x011c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0133  */
    /* JADX WARN: Code duplicated, block: B:44:0x0137  */
    /* JADX WARN: Code duplicated, block: B:55:0x0187  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x0201  */
    /* JADX WARN: Code duplicated, block: B:72:0x0213  */
    /* JADX WARN: Code duplicated, block: B:73:0x0215  */
    /* JADX WARN: Code duplicated, block: B:75:0x021e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0243  */
    /* JADX WARN: Code duplicated, block: B:88:0x0250  */
    /* JADX WARN: Code duplicated, block: B:89:0x0252  */
    /* JADX WARN: Code duplicated, block: B:92:0x026d  */
    /* JADX WARN: Code duplicated, block: B:97:0x028b A[Catch: NameNotFoundException -> 0x0293, TRY_LEAVE, TryCatch #5 {NameNotFoundException -> 0x0293, blocks: (B:95:0x0285, B:97:0x028b), top: B:125:0x0285 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x028e A[PHI: r4 r17
      0x028e: PHI (r4v11 int) = (r4v10 int), (r4v13 int) binds: [B:101:0x0293, B:96:0x0289] A[DONT_GENERATE, DONT_INLINE]
      0x028e: PHI (r17v3 boolean) = (r17v2 boolean), (r17v5 boolean) binds: [B:101:0x0293, B:96:0x0289] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final vel d0(String str) {
        String str2;
        long j;
        boolean z;
        long j2;
        boolean zB;
        boolean z2;
        String str3;
        Class<?> clsLoadClass;
        Object objInvoke;
        long jA;
        long jMin;
        Boolean boolL0;
        boolean z3;
        boolean z4;
        String str4;
        String str5;
        Boolean boolL1;
        boolean zBooleanValue;
        f4l f4lVar;
        String strF0;
        boolean z5;
        int i;
        int i2;
        long j3;
        ApplicationInfo applicationInfo;
        int extensionVersion;
        P();
        String strF1 = f0();
        String strG0 = g0();
        a0();
        String str6 = this.v;
        a0();
        long j4 = this.w;
        a0();
        ual.p(this.x);
        String str7 = this.x;
        f4l f4lVar2 = (f4l) this.q;
        zrk zrkVar = f4lVar2.v;
        k2l k2lVar = f4lVar2.x;
        zrk zrkVar2 = f4lVar2.v;
        Context context = f4lVar2.q;
        h3l h3lVar = f4lVar2.w;
        gcl gclVar = f4lVar2.A;
        zrkVar.f0();
        a0();
        P();
        long j5 = this.z;
        if (j5 == 0) {
            f4l.k(gclVar);
            f4l f4lVar3 = (f4l) gclVar.q;
            String packageName = context.getPackageName();
            gclVar.P();
            ual.m(packageName);
            PackageManager packageManager = context.getPackageManager();
            z = false;
            MessageDigest messageDigestU0 = gcl.u0();
            long jV0 = -1;
            if (messageDigestU0 == null) {
                k2l k2lVar2 = f4lVar3.x;
                f4l.m(k2lVar2);
                k2lVar2.x.a("Could not get MD5 instance");
                str2 = str6;
                j = j4;
            } else {
                if (packageManager != null) {
                    try {
                        if (gclVar.K0(context, packageName)) {
                            str2 = str6;
                            j = j4;
                            jV0 = 0;
                        } else {
                            str2 = str6;
                            try {
                                j = j4;
                                try {
                                    Signature[] signatureArr = ufk.a(context).a(64, f4lVar3.q.getPackageName()).signatures;
                                    if (signatureArr == null || signatureArr.length <= 0) {
                                        k2l k2lVar3 = f4lVar3.x;
                                        f4l.m(k2lVar3);
                                        k2lVar3.A.a("Could not get signatures");
                                    } else {
                                        jV0 = gcl.v0(messageDigestU0.digest(signatureArr[0].toByteArray()));
                                    }
                                } catch (PackageManager.NameNotFoundException e) {
                                    e = e;
                                    k2l k2lVar4 = f4lVar3.x;
                                    f4l.m(k2lVar4);
                                    k2lVar4.x.b("Package name not found", e);
                                    j2 = 0;
                                }
                            } catch (PackageManager.NameNotFoundException e2) {
                                e = e2;
                                j = j4;
                                k2l k2lVar5 = f4lVar3.x;
                                f4l.m(k2lVar5);
                                k2lVar5.x.b("Package name not found", e);
                                j2 = 0;
                                this.z = j2;
                                zB = f4lVar2.b();
                                f4l.k(h3lVar);
                                boolean z6 = !h3lVar.I;
                                P();
                                if (f4lVar2.b()) {
                                    if (zrkVar2.j0(null, z0l.H0)) {
                                        f4l.m(k2lVar);
                                        k2lVar.F.a("Disabled IID for tests.");
                                        z2 = zB;
                                        str3 = null;
                                    } else {
                                        try {
                                            clsLoadClass = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                                            if (clsLoadClass == null) {
                                                z2 = zB;
                                            } else {
                                                z2 = zB;
                                                try {
                                                    Object[] objArr = {context};
                                                    str3 = null;
                                                    objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, objArr);
                                                    if (objInvoke != null) {
                                                        try {
                                                            str3 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                                                        } catch (Exception unused) {
                                                            f4l.m(k2lVar);
                                                            k2lVar.C.a("Failed to retrieve Firebase Instance Id");
                                                            str3 = null;
                                                        }
                                                    }
                                                } catch (Exception unused2) {
                                                    f4l.m(k2lVar);
                                                    k2lVar.B.a("Failed to obtain Firebase Analytics instance");
                                                }
                                            }
                                        } catch (ClassNotFoundException unused3) {
                                        }
                                        str3 = null;
                                    }
                                } else {
                                    z2 = zB;
                                    str3 = null;
                                }
                                f4l.k(h3lVar);
                                jA = h3lVar.x.a();
                                long j6 = j2;
                                jMin = f4lVar2.W;
                                if (jA != 0) {
                                    jMin = Math.min(jMin, jA);
                                }
                                a0();
                                int i3 = this.F;
                                boolL0 = zrkVar2.l0("google_analytics_adid_collection_enabled");
                                if (boolL0 != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                f4l.k(h3lVar);
                                h3lVar.P();
                                long j7 = jMin;
                                boolean z7 = h3lVar.e0().getBoolean("deferred_analytics_collection", z);
                                if (zrkVar2.o0("google_analytics_default_allow_ad_personalization_signals", true) != izk.w) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                Boolean boolValueOf = Boolean.valueOf(z4);
                                List list = this.C;
                                String strG = h3lVar.g0().g();
                                str4 = this.D;
                                if (str4 == null) {
                                    f4l.k(gclVar);
                                    byte[] bArr = new byte[16];
                                    gclVar.d1().nextBytes(bArr);
                                    str4 = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
                                    this.D = str4;
                                }
                                if (h3lVar.g0().i(kzk.u)) {
                                    P();
                                    if (this.I != 0) {
                                        f4lVar2.C.getClass();
                                        long jCurrentTimeMillis = System.currentTimeMillis() - this.I;
                                        if (this.H != null) {
                                            e0();
                                        }
                                    }
                                    if (this.H == null) {
                                        e0();
                                    }
                                    str5 = this.H;
                                } else {
                                    str5 = null;
                                }
                                boolL1 = zrkVar2.l0("google_analytics_sgtm_upload_enabled");
                                if (boolL1 == null) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = boolL1.booleanValue();
                                }
                                f4l.k(gclVar);
                                f4lVar = (f4l) gclVar.q;
                                String str8 = str4;
                                strF0 = f0();
                                String str9 = str5;
                                if (f4lVar.q.getPackageManager() == null) {
                                    z5 = zBooleanValue;
                                    j3 = 0;
                                } else {
                                    try {
                                        z5 = zBooleanValue;
                                        i = 0;
                                        try {
                                            applicationInfo = ((Context) ufk.a(f4lVar.q).a).getPackageManager().getApplicationInfo(strF0, 0);
                                            if (applicationInfo != null) {
                                                i2 = applicationInfo.targetSdkVersion;
                                            } else {
                                                i2 = i;
                                            }
                                        } catch (PackageManager.NameNotFoundException unused4) {
                                            k2l k2lVar6 = f4lVar.x;
                                            f4l.m(k2lVar6);
                                            k2lVar6.D.b("PackageManager failed to find running app: app_id", strF0);
                                        }
                                    } catch (PackageManager.NameNotFoundException unused5) {
                                        z5 = zBooleanValue;
                                        i = 0;
                                    }
                                    j3 = i2;
                                }
                                f4l.k(h3lVar);
                                int i4 = h3lVar.g0().b;
                                f4l.k(h3lVar);
                                h3lVar.P();
                                long j8 = j3;
                                String str10 = hzk.b(h3lVar.e0().getString("dma_consent_settings", null)).b;
                                f4l.k(gclVar);
                                if (Build.VERSION.SDK_INT >= 30) {
                                    extensionVersion = 0;
                                } else {
                                    extensionVersion = 0;
                                }
                                f4l.k(gclVar);
                                gclVar.P();
                                String str11 = zrkVar2.u;
                                String strValueOf = String.valueOf(lzk.h(zrkVar2.o0("google_analytics_default_allow_ad_personalization_signals", true)));
                                long j9 = f4lVar2.W;
                                byte bD = q8k.d(f4lVar2.r().g0());
                                long j10 = f4lVar2.X;
                                long jA2 = h3lVar.G.a();
                                o1l o1lVar = f4lVar2.z;
                                f4l.l(o1lVar);
                                o1lVar.P();
                                return new vel(strF1, strG0, str2, j, str7, 192000L, j6, str, z2, z6, str3, j7, i3, z3, z7, boolValueOf, this.A, list, strG, str8, str9, z5, j8, i4, str10, extensionVersion, 0L, str11, strValueOf, j9, bD, j10, jA2, o1lVar.v, h3lVar.C.a());
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e3) {
                        e = e3;
                        str2 = str6;
                    }
                } else {
                    str2 = str6;
                    j = j4;
                }
                j2 = 0;
                this.z = j2;
            }
            j2 = jV0;
            this.z = j2;
        } else {
            str2 = str6;
            j = j4;
            z = false;
            j2 = j5;
        }
        zB = f4lVar2.b();
        f4l.k(h3lVar);
        boolean z8 = !h3lVar.I;
        P();
        if (f4lVar2.b()) {
            z2 = zB;
            str3 = null;
        } else {
            if (zrkVar2.j0(null, z0l.H0)) {
                f4l.m(k2lVar);
                k2lVar.F.a("Disabled IID for tests.");
                z2 = zB;
                str3 = null;
            } else {
                clsLoadClass = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                if (clsLoadClass == null) {
                    z2 = zB;
                } else {
                    z2 = zB;
                    Object[] objArr2 = {context};
                    str3 = null;
                    objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, objArr2);
                    if (objInvoke != null) {
                        str3 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                    }
                }
                str3 = null;
            }
        }
        f4l.k(h3lVar);
        jA = h3lVar.x.a();
        long j11 = j2;
        jMin = f4lVar2.W;
        if (jA != 0) {
            jMin = Math.min(jMin, jA);
        }
        a0();
        int i5 = this.F;
        boolL0 = zrkVar2.l0("google_analytics_adid_collection_enabled");
        if (boolL0 != null || boolL0.booleanValue()) {
            z3 = true;
        } else {
            z3 = z;
        }
        f4l.k(h3lVar);
        h3lVar.P();
        long j12 = jMin;
        boolean z9 = h3lVar.e0().getBoolean("deferred_analytics_collection", z);
        if (zrkVar2.o0("google_analytics_default_allow_ad_personalization_signals", true) != izk.w) {
            z4 = true;
        } else {
            z4 = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z4);
        List list2 = this.C;
        String strG2 = h3lVar.g0().g();
        str4 = this.D;
        if (str4 == null) {
            f4l.k(gclVar);
            byte[] bArr2 = new byte[16];
            gclVar.d1().nextBytes(bArr2);
            str4 = String.format(Locale.US, "%032x", new BigInteger(1, bArr2));
            this.D = str4;
        }
        if (h3lVar.g0().i(kzk.u)) {
            str5 = null;
        } else {
            P();
            if (this.I != 0) {
                f4lVar2.C.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.I;
                if (this.H != null && jCurrentTimeMillis2 > 86400000 && this.J == null) {
                    e0();
                }
            }
            if (this.H == null) {
                e0();
            }
            str5 = this.H;
        }
        boolL1 = zrkVar2.l0("google_analytics_sgtm_upload_enabled");
        if (boolL1 == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = boolL1.booleanValue();
        }
        f4l.k(gclVar);
        f4lVar = (f4l) gclVar.q;
        String str12 = str4;
        strF0 = f0();
        String str13 = str5;
        if (f4lVar.q.getPackageManager() == null) {
            z5 = zBooleanValue;
            j3 = 0;
        } else {
            z5 = zBooleanValue;
            i = 0;
            applicationInfo = ((Context) ufk.a(f4lVar.q).a).getPackageManager().getApplicationInfo(strF0, 0);
            if (applicationInfo != null) {
                i2 = applicationInfo.targetSdkVersion;
            } else {
                i2 = i;
            }
            j3 = i2;
        }
        f4l.k(h3lVar);
        int i6 = h3lVar.g0().b;
        f4l.k(h3lVar);
        h3lVar.P();
        long j13 = j3;
        String str14 = hzk.b(h3lVar.e0().getString("dma_consent_settings", null)).b;
        f4l.k(gclVar);
        if (Build.VERSION.SDK_INT >= 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            extensionVersion = 0;
        } else {
            extensionVersion = SdkExtensions.getExtensionVersion(1000000);
        }
        f4l.k(gclVar);
        gclVar.P();
        String str15 = zrkVar2.u;
        String strValueOf2 = String.valueOf(lzk.h(zrkVar2.o0("google_analytics_default_allow_ad_personalization_signals", true)));
        long j14 = f4lVar2.W;
        byte bD2 = q8k.d(f4lVar2.r().g0());
        long j15 = f4lVar2.X;
        long jA3 = h3lVar.G.a();
        o1l o1lVar2 = f4lVar2.z;
        f4l.l(o1lVar2);
        o1lVar2.P();
        return new vel(strF1, strG0, str2, j, str7, 192000L, j11, str, z2, z8, str3, j12, i5, z3, z9, boolValueOf2, this.A, list2, strG2, str12, str13, z5, j13, i6, str14, extensionVersion, 0L, str15, strValueOf2, j14, bD2, j15, jA3, o1lVar2.v, h3lVar.C.a());
    }

    public final void e0() {
        String str;
        P();
        f4l f4lVar = (f4l) this.q;
        h3l h3lVar = f4lVar.w;
        k2l k2lVar = f4lVar.x;
        f4l.k(h3lVar);
        if (h3lVar.g0().i(kzk.u)) {
            byte[] bArr = new byte[16];
            gcl gclVar = f4lVar.A;
            f4l.k(gclVar);
            gclVar.d1().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            f4l.m(k2lVar);
            k2lVar.E.a("Analytics Storage consent is not granted");
            str = null;
        }
        f4l.m(k2lVar);
        k2lVar.E.a("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.H = str;
        f4lVar.C.getClass();
        this.I = System.currentTimeMillis();
    }

    public final String f0() {
        a0();
        ual.p(this.u);
        return this.u;
    }

    public final String g0() {
        P();
        a0();
        ual.p(this.G);
        return this.G;
    }
}
