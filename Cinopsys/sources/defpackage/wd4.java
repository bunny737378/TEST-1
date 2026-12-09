package defpackage;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wd4 implements zd4 {
    @Override // defpackage.zd4
    public final List a(String str) throws UnknownHostException {
        str.getClass();
        yib yibVar = yib.a;
        yib.a.getClass();
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            allByName.getClass();
            return ze0.e1(allByName);
        } catch (NullPointerException e) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e);
            throw unknownHostException;
        }
    }

    @Override // defpackage.zd4
    public final bh8 b(yd4 yd4Var) {
        yib yibVar = yib.a;
        yib.a.getClass();
        return new bh8(oyg.l, k07.b, yd4Var);
    }

    public final String toString() {
        return "Dns.SYSTEM";
    }
}
