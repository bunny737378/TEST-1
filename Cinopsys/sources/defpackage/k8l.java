package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k8l implements Callable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ a7l c;

    public /* synthetic */ k8l(boolean z, String str, a7l a7lVar) {
        this.a = z;
        this.b = str;
        this.c = a7lVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        boolean z = this.a;
        String str = this.b;
        a7l a7lVar = this.c;
        String str2 = (z || !kbl.b(str, a7lVar, true, false).b) ? "not allowed" : "debug cert rejected";
        int i = 0;
        while (true) {
            if (i >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    break;
                }
                i++;
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        ual.p(messageDigest);
        byte[] bArrDigest = messageDigest.digest(a7lVar.h);
        char[] cArr = new char[bArrDigest.length << 1];
        int i2 = 0;
        for (byte b : bArrDigest) {
            char[] cArr2 = pyk.k0;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
            i2 += 2;
        }
        StringBuilder sbT = tb2.t(str2, ": pkg=", str, ", sha256=", new String(cArr));
        sbT.append(", atk=");
        sbT.append(z);
        sbT.append(", ver=12451000.false");
        return sbT.toString();
    }
}
