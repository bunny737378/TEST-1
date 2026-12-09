package defpackage;

import com.google.api.client.googleapis.GoogleUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class gi4 extends u1 {
    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    static {
        Integer num = GoogleUtils.b;
        boolean z = true;
        if (num.intValue() == 1) {
            Integer num2 = GoogleUtils.c;
            if (num2.intValue() < 32 && (num2.intValue() != 31 || GoogleUtils.d.intValue() < 1)) {
                if (num.intValue() < 2) {
                    z = false;
                }
            }
        } else if (num.intValue() < 2) {
            z = false;
        }
        Object[] objArr = {GoogleUtils.a};
        if (z) {
            return;
        }
        ds.r(i53.C("You are currently running with version %s of google-api-client. You need at least version 1.31.1 of google-api-client to run version 2.9.2 of the Google Drive API library.", objArr));
    }

    public final vjk b() {
        return new vjk(this);
    }
}
