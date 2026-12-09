package com.cinopsys.movieshows.core.database.db;

import defpackage.cvg;
import defpackage.lq9;
import defpackage.mp4;
import defpackage.nq9;
import defpackage.ok5;
import defpackage.r1d;
import defpackage.x87;
import defpackage.ygd;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ModerationDatabase_Impl extends ModerationDatabase {
    public final cvg j = new cvg(new ok5((Object) this, (byte) 13));

    @Override // defpackage.tgd
    public final List b(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // defpackage.tgd
    public final x87 c() {
        return new x87(this, new LinkedHashMap(), new LinkedHashMap(), "blocked_users", "hidden_comments");
    }

    @Override // defpackage.tgd
    public final ygd d() {
        return new nq9(this);
    }

    @Override // defpackage.tgd
    public final Set f() {
        return new LinkedHashSet();
    }

    @Override // defpackage.tgd
    public final Map g() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(r1d.a(lq9.class), mp4.q);
        return linkedHashMap;
    }

    @Override // defpackage.tgd
    public final Map h() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(r1d.a(lq9.class), mp4.q);
        return linkedHashMap;
    }

    @Override // com.cinopsys.movieshows.core.database.db.ModerationDatabase
    public final lq9 j() {
        return (lq9) this.j.getValue();
    }
}
