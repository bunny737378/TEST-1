package defpackage;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class sq4 implements tq4 {
    public final /* synthetic */ byte q;
    public final fr4 t;

    public /* synthetic */ sq4(fr4 fr4Var, byte b) {
        this.q = b;
        this.t = fr4Var;
    }

    @Override // defpackage.tq4
    public final Object c() throws GeneralSecurityException {
        byte b = this.q;
        fr4 fr4Var = this.t;
        Exception exc = null;
        int i = 0;
        switch (b) {
            case 0:
                String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < 2; i2++) {
                    Provider provider = Security.getProvider(strArr[i2]);
                    if (provider != null) {
                        arrayList.add(provider);
                    }
                }
                int size = arrayList.size();
                Exception exc2 = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    try {
                        return fr4Var.d((Provider) obj);
                    } catch (Exception e) {
                        if (exc2 == null) {
                            exc2 = e;
                        }
                    }
                }
                return fr4Var.d(null);
            default:
                String[] strArr2 = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
                ArrayList arrayList2 = new ArrayList();
                for (int i3 = 0; i3 < 3; i3++) {
                    Provider provider2 = Security.getProvider(strArr2[i3]);
                    if (provider2 != null) {
                        arrayList2.add(provider2);
                    }
                }
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    try {
                        return fr4Var.d((Provider) obj2);
                    } catch (Exception e2) {
                        if (exc == null) {
                            exc = e2;
                        }
                    }
                }
                throw new GeneralSecurityException("No good Provider found.", exc);
        }
    }
}
