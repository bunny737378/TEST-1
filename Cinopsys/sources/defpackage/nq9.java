package defpackage;

import com.cinopsys.movieshows.core.database.db.ModerationDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class nq9 extends ygd {
    public final /* synthetic */ ModerationDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq9(ModerationDatabase_Impl moderationDatabase_Impl) {
        super(1, "c8ecb74bf800c0559dacd9a20890747e", "c9ef12be228c172b56714af869fef854");
        this.d = moderationDatabase_Impl;
    }

    @Override // defpackage.ygd
    public final void a(bjd bjdVar) {
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `blocked_users` (`key` TEXT NOT NULL, `name` TEXT NOT NULL, `service` TEXT NOT NULL, `slug_key` TEXT, `blocked_at` INTEGER NOT NULL, PRIMARY KEY(`key`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `hidden_comments` (`ref` TEXT NOT NULL, `service` TEXT NOT NULL, `author_name` TEXT, `snippet` TEXT NOT NULL, `subject_title` TEXT, `hidden_at` INTEGER NOT NULL, PRIMARY KEY(`ref`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        qt.u(bjdVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c8ecb74bf800c0559dacd9a20890747e')");
    }

    @Override // defpackage.ygd
    public final void b(bjd bjdVar) {
        qt.u(bjdVar, "DROP TABLE IF EXISTS `blocked_users`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `hidden_comments`");
    }

    @Override // defpackage.ygd
    public final Object c(bjd bjdVar, la3 la3Var) {
        Object objA = this.d.e().a(bjdVar, la3Var);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objA != jc3Var) {
            objA = woiVar;
        }
        return objA == jc3Var ? objA : woiVar;
    }

    @Override // defpackage.ygd
    public final Object d(bjd bjdVar, ce1 ce1Var) {
        Object objD0 = leg.d0(bjdVar, ce1Var);
        return objD0 == jc3.q ? objD0 : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x018b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0197  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.ygd
    public final Object e(bjd bjdVar, la3 la3Var) {
        mq9 mq9Var;
        rwg rwgVar;
        rwg rwgVar2;
        bjd bjdVar2 = bjdVar;
        if (la3Var instanceof mq9) {
            mq9Var = (mq9) la3Var;
            int i = mq9Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                mq9Var.A = i - Integer.MIN_VALUE;
            } else {
                mq9Var = new mq9(this, la3Var);
            }
        } else {
            mq9Var = new mq9(this, la3Var);
        }
        Object objD0 = mq9Var.y;
        int i2 = mq9Var.A;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                rwg rwgVar3 = mq9Var.w;
                bjd bjdVar3 = mq9Var.v;
                d26.N(objD0);
                rwgVar = rwgVar3;
                bjdVar2 = bjdVar3;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rwgVar2 = mq9Var.x;
                d26.N(objD0);
            }
            rwg rwgVar4 = (rwg) objD0;
            return !rwgVar2.equals(rwgVar4) ? new xgd(false, b3.m("hidden_comments(com.cinopsys.movieshows.core.database.entity.HiddenCommentEntity).\n Expected:\n", rwgVar2, "\n Found:\n", rwgVar4)) : new xgd(true, null);
        }
        d26.N(objD0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("key", new lwg("key", "TEXT", true, 1, null, 1));
        linkedHashMap.put("name", new lwg("name", "TEXT", true, 0, null, 1));
        linkedHashMap.put("service", new lwg("service", "TEXT", true, 0, null, 1));
        linkedHashMap.put("slug_key", new lwg("slug_key", "TEXT", false, 0, null, 1));
        rwgVar = new rwg("blocked_users", linkedHashMap, b3.q(linkedHashMap, "blocked_at", new lwg("blocked_at", "INTEGER", true, 0, null, 1)), new LinkedHashSet());
        mq9Var.v = bjdVar2;
        mq9Var.w = rwgVar;
        mq9Var.A = 1;
        objD0 = vbb.D0(bjdVar2, "blocked_users", mq9Var);
        if (objD0 != jc3Var) {
        }
        return jc3Var;
        rwg rwgVar5 = (rwg) objD0;
        if (!rwgVar.equals(rwgVar5)) {
            return new xgd(false, b3.m("blocked_users(com.cinopsys.movieshows.core.database.entity.BlockedUserEntity).\n Expected:\n", rwgVar, "\n Found:\n", rwgVar5));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("ref", new lwg("ref", "TEXT", true, 1, null, 1));
        linkedHashMap2.put("service", new lwg("service", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("author_name", new lwg("author_name", "TEXT", false, 0, null, 1));
        linkedHashMap2.put("snippet", new lwg("snippet", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("subject_title", new lwg("subject_title", "TEXT", false, 0, null, 1));
        rwg rwgVar6 = new rwg("hidden_comments", linkedHashMap2, b3.q(linkedHashMap2, "hidden_at", new lwg("hidden_at", "INTEGER", true, 0, null, 1)), new LinkedHashSet());
        mq9Var.v = null;
        mq9Var.w = null;
        mq9Var.x = rwgVar6;
        mq9Var.A = 2;
        objD0 = vbb.D0(bjdVar2, "hidden_comments", mq9Var);
        if (objD0 != jc3Var) {
            rwgVar2 = rwgVar6;
            rwg rwgVar7 = (rwg) objD0;
            if (!rwgVar2.equals(rwgVar7)) {
            }
        }
        return jc3Var;
    }
}
