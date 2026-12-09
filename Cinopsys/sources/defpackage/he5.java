package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.net.URI;

/* JADX INFO: loaded from: classes.dex */
public final class he5 extends pbb {
    public static final pv e = pv.d();
    public final jaa c;
    public final Context d;

    public he5(jaa jaaVar, Context context) {
        this.d = context;
        this.c = jaaVar;
    }

    @Override // defpackage.pbb
    public final boolean a() {
        URI uriCreate;
        jaa jaaVar = this.c;
        String strD = jaaVar.D();
        boolean zIsEmpty = strD == null ? true : strD.trim().isEmpty();
        pv pvVar = e;
        if (zIsEmpty) {
            pvVar.f("URL is missing:" + jaaVar.D());
            return false;
        }
        String strD2 = jaaVar.D();
        if (strD2 == null) {
            uriCreate = null;
        } else {
            try {
                uriCreate = URI.create(strD2);
            } catch (IllegalArgumentException | IllegalStateException e2) {
                pvVar.g("getResultUrl throws exception %s", e2.getMessage());
                uriCreate = null;
            }
        }
        if (uriCreate == null) {
            pvVar.f("URL cannot be parsed");
            return false;
        }
        Context context = this.d;
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("firebase_performance_whitelisted_domains", "array", context.getPackageName());
        if (identifier != 0) {
            pv.d().a("Detected domain allowlist, only allowlisted domains will be measured.");
            if (i53.j == null) {
                i53.j = resources.getStringArray(identifier);
            }
            String host = uriCreate.getHost();
            if (host != null) {
                String[] strArr = i53.j;
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        pvVar.f("URL fails allowlist rule: " + uriCreate);
                        return false;
                    }
                    if (host.contains(strArr[i])) {
                        break;
                    }
                    i++;
                }
            }
        }
        String host2 = uriCreate.getHost();
        if (host2 == null || host2.trim().isEmpty() || host2.length() > 255) {
            pvVar.f("URL host is null or invalid");
            return false;
        }
        String scheme = uriCreate.getScheme();
        if (scheme == null || !("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))) {
            pvVar.f("URL scheme is null or invalid");
            return false;
        }
        if (uriCreate.getUserInfo() != null) {
            pvVar.f("URL user info is null");
            return false;
        }
        int port = uriCreate.getPort();
        if (port != -1 && port <= 0) {
            pvVar.f("URL port is less than or equal to 0");
            return false;
        }
        iaa iaaVarV = jaaVar.F() ? jaaVar.v() : null;
        if (iaaVarV == null || iaaVarV == iaa.t) {
            pvVar.f("HTTP Method is null or invalid: " + jaaVar.v());
            return false;
        }
        if (jaaVar.G() && jaaVar.w() <= 0) {
            pvVar.f("HTTP ResponseCode is a negative value:" + jaaVar.w());
            return false;
        }
        if (jaaVar.H() && jaaVar.y() < 0) {
            pvVar.f("Request Payload is a negative value:" + jaaVar.y());
            return false;
        }
        if (jaaVar.I() && jaaVar.z() < 0) {
            pvVar.f("Response Payload is a negative value:" + jaaVar.z());
            return false;
        }
        if (!jaaVar.E() || jaaVar.t() <= 0) {
            pvVar.f("Start time of the request is null, or zero, or a negative value:" + jaaVar.t());
            return false;
        }
        if (jaaVar.J() && jaaVar.A() < 0) {
            pvVar.f("Time to complete the request is a negative value:" + jaaVar.A());
            return false;
        }
        if (jaaVar.L() && jaaVar.C() < 0) {
            pvVar.f("Time from the start of the request to the start of the response is null or a negative value:" + jaaVar.C());
            return false;
        }
        if (!jaaVar.K() || jaaVar.B() <= 0) {
            pvVar.f("Time from the start of the request to the end of the response is null, negative or zero:" + jaaVar.B());
            return false;
        }
        if (jaaVar.G()) {
            return true;
        }
        pvVar.f("Did not receive a HTTP Response Code");
        return false;
    }
}
