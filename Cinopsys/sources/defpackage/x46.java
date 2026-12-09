package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class x46 {
    public static x46 c;
    public final Context a;
    public volatile String b;

    public x46(Context context) {
        this.a = context.getApplicationContext();
    }

    public static x46 a(Context context) {
        x46 x46Var;
        ual.p(context);
        synchronized (x46.class) {
            x46Var = c;
            if (x46Var == null) {
                lwk lwkVar = kbl.a;
                synchronized (kbl.class) {
                    try {
                        if (kbl.e == null) {
                            kbl.e = context.getApplicationContext();
                        } else {
                            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                x46Var = new x46(context);
                c = x46Var;
            }
        }
        return x46Var;
    }

    public static final boolean c(PackageInfo packageInfo, boolean z) {
        mqk mqkVar;
        int iHighestOneBit;
        if (packageInfo != null) {
            if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            try {
                mqk mqkVar2 = z ? lal.c : lal.b;
                int i = Build.VERSION.SDK_INT;
                if (i < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] byteArray = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        byteArray = signatureArr[0].toByteArray();
                    }
                    if (byteArray != null) {
                        enk enkVar = bpk.t;
                        Object[] objArr = {byteArray};
                        e77.g0(1, objArr);
                        mqkVar = new mqk(1, objArr);
                    } else {
                        enk enkVar2 = bpk.t;
                        mqkVar = mqk.w;
                    }
                } else {
                    if (i < 28) {
                        throw new IllegalStateException();
                    }
                    SigningInfo signingInfo = packageInfo.signingInfo;
                    if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                        enk enkVar3 = bpk.t;
                        mqkVar = mqk.w;
                    } else {
                        enk enkVar4 = bpk.t;
                        Object[] objArrCopyOf = new Object[4];
                        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                        int length = signingCertificateHistory.length;
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < length) {
                            byte[] byteArray2 = signingCertificateHistory[i2].toByteArray();
                            byteArray2.getClass();
                            int length2 = objArrCopyOf.length;
                            int i4 = i3 + 1;
                            if (i4 < 0) {
                                throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                            }
                            if (i4 <= length2) {
                                iHighestOneBit = length2;
                            } else {
                                iHighestOneBit = (length2 >> 1) + length2 + 1;
                                if (iHighestOneBit < i4) {
                                    iHighestOneBit = Integer.highestOneBit(i3) << 1;
                                }
                                if (iHighestOneBit < 0) {
                                    iHighestOneBit = Integer.MAX_VALUE;
                                }
                            }
                            if (iHighestOneBit > length2) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iHighestOneBit);
                            }
                            objArrCopyOf[i3] = byteArray2;
                            i2++;
                            i3 = i4;
                        }
                        mqkVar = i3 == 0 ? mqk.w : new mqk(i3, objArrCopyOf);
                    }
                }
                if (mqkVar.isEmpty()) {
                    throw new IllegalArgumentException("Unable to obtain package certificate history.");
                }
                bpk bpkVarI = mqkVar.i();
                int size = bpkVarI.size();
                int i5 = 0;
                while (i5 < size) {
                    byte[] bArr = (byte[]) bpkVarI.get(i5);
                    enk enkVarL = mqkVar2.listIterator(0);
                    do {
                        int i6 = i5 + 1;
                        if (!enkVarL.hasNext()) {
                            i5 = i6;
                        }
                    } while (!Arrays.equals(bArr, (byte[]) enkVarL.next()));
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z ? d(packageInfo, lal.a) : d(packageInfo, lal.a[0])) == null) {
                    return false;
                }
            }
        }
        return false;
    }

    public static i5l d(PackageInfo packageInfo, i5l... i5lVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            a7l a7lVar = new a7l(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < i5lVarArr.length; i++) {
                if (i5lVarArr[i].equals(a7lVar)) {
                    return i5lVarArr[i];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0159  */
    public final boolean b(int i) {
        xfl xflVarQ;
        xfl xflVarQ2;
        ApplicationInfo applicationInfo;
        String[] packagesForUid = this.a.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            xflVarQ = xfl.q("no pkgs");
        } else {
            xflVarQ = null;
            for (String str : packagesForUid) {
                if (str == null) {
                    xflVarQ = xfl.q("null pkg");
                } else if (str.equals(this.b)) {
                    xflVarQ = xfl.e;
                } else {
                    lwk lwkVar = kbl.a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            kbl.a();
                            boolean zL = ((elk) kbl.c).L();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            if (zL) {
                                qzk qzkVar = new qzk();
                                qzkVar.d(str);
                                qzkVar.e(m46.a(this.a));
                                qzkVar.f();
                                u17 u17VarG = qzkVar.g();
                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                                try {
                                    ual.p(kbl.e);
                                    try {
                                        kbl.a();
                                        ual.p(kbl.e);
                                        qcl qclVarB = u17VarG.b(kbl.e);
                                        try {
                                            boolean zA = u17VarG.a();
                                            nmk nmkVar = kbl.c;
                                            udl udlVarK = zA ? ((elk) nmkVar).K(qclVarB) : ((elk) nmkVar).M(qclVarB);
                                            if (udlVarK.d()) {
                                                udlVarK.i();
                                                xflVarQ2 = xfl.t();
                                            } else {
                                                String strE = udlVarK.e();
                                                PackageManager.NameNotFoundException nameNotFoundException = udlVarK.f() == 4 ? new PackageManager.NameNotFoundException() : null;
                                                if (strE == null) {
                                                    strE = "error checking package certificate";
                                                }
                                                udlVarK.i();
                                                udlVarK.f();
                                                xflVarQ2 = xfl.u(strE, nameNotFoundException);
                                            }
                                        } catch (RemoteException e) {
                                            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                                            xflVarQ2 = xfl.r(e, "module call");
                                        }
                                    } catch (dl4 e2) {
                                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                                        xflVarQ2 = xfl.r(e2, "module init: ".concat(String.valueOf(e2.getMessage())));
                                    }
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                } catch (Throwable th) {
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                    throw th;
                                }
                            } else {
                                try {
                                    PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(str, Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                                    boolean zA2 = m46.a(this.a);
                                    if (packageInfo == null) {
                                        xflVarQ2 = xfl.q("null pkg");
                                    } else {
                                        Signature[] signatureArr = packageInfo.signatures;
                                        if (signatureArr == null || signatureArr.length != 1) {
                                            xflVarQ2 = xfl.q("single cert required");
                                        } else {
                                            a7l a7lVar = new a7l(packageInfo.signatures[0].toByteArray());
                                            String str2 = packageInfo.packageName;
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                            try {
                                                xfl xflVarB = kbl.b(str2, a7lVar, zA2, false);
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                if (!xflVarB.b || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0) {
                                                    xflVarQ2 = xflVarB;
                                                } else {
                                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                                    try {
                                                        xfl xflVarB2 = kbl.b(str2, a7lVar, false, true);
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        if (xflVarB2.b) {
                                                            xflVarQ2 = xfl.q("debuggable release cert app rejected");
                                                        } else {
                                                            xflVarQ2 = xflVarB;
                                                        }
                                                    } catch (Throwable th2) {
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                throw th3;
                                            }
                                        }
                                    }
                                } catch (PackageManager.NameNotFoundException e3) {
                                    xflVarQ = xfl.r(e3, "no pkg ".concat(str));
                                }
                            }
                        } catch (Throwable th4) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th4;
                        }
                    } catch (RemoteException | dl4 e4) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e4);
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    }
                    if (xflVarQ2.b) {
                        this.b = str;
                    }
                    xflVarQ = xflVarQ2;
                }
                if (!xflVarQ.b) {
                }
            }
            ual.p(xflVarQ);
        }
        xflVarQ.s();
        return xflVarQ.b;
    }
}
