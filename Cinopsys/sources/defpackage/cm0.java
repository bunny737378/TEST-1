package defpackage;

import android.accounts.Account;
import android.os.Bundle;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cm0 {
    public List a;
    public String b;
    public boolean c;
    public boolean d;
    public Account e;
    public String f;
    public String g;
    public boolean h;
    public Bundle i;
    public boolean j;
    public int k;

    public final AuthorizationRequest a() {
        return new AuthorizationRequest(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
    }

    public final void b(Account account) {
        this.e = account;
    }

    public final void c(List list) {
        boolean z = false;
        if (list != null && !list.isEmpty()) {
            z = true;
        }
        ual.j("requestedScopes cannot be null or empty", z);
        this.a = list;
    }
}
