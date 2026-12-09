package defpackage;

import android.util.Base64;
import android.util.Log;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class ot6 {
    public static final qpb c = new qpb("|S||P|");
    public static final qpb d = new qpb("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final q97 a;
    public final String b;

    /* JADX WARN: Code duplicated, block: B:12:0x0043  */
    public ot6(nd5 nd5Var) {
        nd5Var.a();
        this.a = new q97(nd5Var.a, "com.google.android.gms.appid");
        nd5Var.a();
        de5 de5Var = nd5Var.c;
        String str = de5Var.e;
        if (str == null) {
            nd5Var.a();
            str = de5Var.b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length == 4) {
                    str = strArrSplit[1];
                    if (str.isEmpty()) {
                        str = null;
                    }
                } else {
                    str = null;
                }
            }
        }
        this.b = str;
    }

    public final String a() {
        PublicKey publicKeyGeneratePublic;
        qpb qpbVar = d;
        qpbVar.getClass();
        byte b = 2;
        ja3 ja3Var = null;
        q97 q97Var = this.a;
        nq6 nq6Var = new nq6(b, ja3Var, q97Var, qpbVar);
        ip4 ip4Var = ip4.q;
        String str = (String) bf3.b0(ip4Var, nq6Var);
        if (str != null) {
            return str;
        }
        qpb qpbVar2 = c;
        qpbVar2.getClass();
        String str2 = (String) bf3.b0(ip4Var, new nq6(b, ja3Var, q97Var, qpbVar2));
        if (str2 == null) {
            return null;
        }
        try {
            publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e2) {
            Log.w("ContentValues", "Invalid key stored " + e2);
            publicKeyGeneratePublic = null;
        }
        if (publicKeyGeneratePublic == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    public final String b() {
        String[] strArr = e;
        int length = strArr.length;
        int i = 0;
        while (true) {
            ja3 ja3Var = null;
            if (i >= length) {
                break;
            }
            String str = (String) bf3.b0(ip4.q, new nq6((byte) 2, ja3Var, (Object) this.a, (Object) new qpb(cg5.n("|T|", this.b, "|", strArr[i]))));
            if (str != null && !str.isEmpty()) {
                if (!str.startsWith("{")) {
                    return str;
                }
                try {
                    return new JSONObject(str).getString("token");
                } catch (JSONException unused) {
                    break;
                }
            }
            i++;
        }
        return null;
    }
}
