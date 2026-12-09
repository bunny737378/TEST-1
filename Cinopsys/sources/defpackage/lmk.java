package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class lmk extends bbl {
    public String v;
    public HashSet w;
    public ve0 x;
    public Long y;
    public Long z;

    /* JADX WARN: Code duplicated, block: B:112:0x0266  */
    /* JADX WARN: Code duplicated, block: B:115:0x0271  */
    /* JADX WARN: Code duplicated, block: B:117:0x027d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0288  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c9 A[Catch: SQLiteException -> 0x02ec, all -> 0x043c, TryCatch #15 {all -> 0x043c, blocks: (B:123:0x02b2, B:126:0x02b9, B:128:0x02c9, B:131:0x02d6, B:134:0x02e9, B:145:0x02f8), top: B:467:0x02a6 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e9 A[Catch: SQLiteException -> 0x02ec, all -> 0x043c, TRY_LEAVE, TryCatch #15 {all -> 0x043c, blocks: (B:123:0x02b2, B:126:0x02b9, B:128:0x02c9, B:131:0x02d6, B:134:0x02e9, B:145:0x02f8), top: B:467:0x02a6 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0320  */
    /* JADX WARN: Code duplicated, block: B:153:0x032e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0345  */
    /* JADX WARN: Code duplicated, block: B:182:0x0444  */
    /* JADX WARN: Code duplicated, block: B:186:0x0457  */
    /* JADX WARN: Code duplicated, block: B:188:0x0478  */
    /* JADX WARN: Code duplicated, block: B:193:0x048c  */
    /* JADX WARN: Code duplicated, block: B:197:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:198:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:202:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:207:0x04df  */
    /* JADX WARN: Code duplicated, block: B:209:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:215:0x0522  */
    /* JADX WARN: Code duplicated, block: B:218:0x052b  */
    /* JADX WARN: Code duplicated, block: B:220:0x0537  */
    /* JADX WARN: Code duplicated, block: B:222:0x0557  */
    /* JADX WARN: Code duplicated, block: B:223:0x055b  */
    /* JADX WARN: Code duplicated, block: B:228:0x0573 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:252:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:257:0x0611  */
    /* JADX WARN: Code duplicated, block: B:260:0x0625  */
    /* JADX WARN: Code duplicated, block: B:310:0x0734  */
    /* JADX WARN: Code duplicated, block: B:315:0x073f  */
    /* JADX WARN: Code duplicated, block: B:321:0x0757  */
    /* JADX WARN: Code duplicated, block: B:327:0x0784  */
    /* JADX WARN: Code duplicated, block: B:329:0x07af  */
    /* JADX WARN: Code duplicated, block: B:331:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:334:0x07c7 A[LOOP:5: B:325:0x077e->B:334:0x07c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:338:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:343:0x07fb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:392:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:505:0x0633 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x0651 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:509:0x061f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:510:0x061f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:515:0x0773 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:516:0x0769 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:520:0x07da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:521:0x07d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:541:0x042a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:556:0x05d4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:563:0x0498 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:0x0486 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:0x0519 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:0x0223 A[EDGE_INSN: B:579:0x0223->B:92:0x0223 BREAK  A[LOOP:20: B:78:0x01db->B:93:0x0228], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0193  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ca A[Catch: all -> 0x023d, SQLiteException -> 0x0242, TRY_LEAVE, TryCatch #17 {all -> 0x023d, blocks: (B:71:0x01c4, B:73:0x01ca, B:76:0x01d4, B:79:0x01dc, B:80:0x01e5, B:81:0x01f5, B:83:0x0204, B:87:0x0210), top: B:469:0x01c4 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01d4 A[Catch: all -> 0x023d, SQLiteException -> 0x0242, TRY_ENTER, TRY_LEAVE, TryCatch #17 {all -> 0x023d, blocks: (B:71:0x01c4, B:73:0x01ca, B:76:0x01d4, B:79:0x01dc, B:80:0x01e5, B:81:0x01f5, B:83:0x0204, B:87:0x0210), top: B:469:0x01c4 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0228 A[LOOP:20: B:78:0x01db->B:93:0x0228, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v158, types: [rrf] */
    /* JADX WARN: Type inference failed for: r0v164, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v165 */
    /* JADX WARN: Type inference failed for: r0v166, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v167 */
    /* JADX WARN: Type inference failed for: r0v168 */
    /* JADX WARN: Type inference failed for: r0v177 */
    /* JADX WARN: Type inference failed for: r0v178 */
    /* JADX WARN: Type inference failed for: r0v180, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v235 */
    /* JADX WARN: Type inference failed for: r0v236 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r12v12, types: [rrf] */
    /* JADX WARN: Type inference failed for: r19v33 */
    /* JADX WARN: Type inference failed for: r19v34 */
    /* JADX WARN: Type inference failed for: r19v36 */
    /* JADX WARN: Type inference failed for: r19v55 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r44v1 */
    /* JADX WARN: Type inference failed for: r44v10 */
    /* JADX WARN: Type inference failed for: r44v11 */
    /* JADX WARN: Type inference failed for: r44v12 */
    /* JADX WARN: Type inference failed for: r44v13 */
    /* JADX WARN: Type inference failed for: r44v14 */
    /* JADX WARN: Type inference failed for: r44v15 */
    /* JADX WARN: Type inference failed for: r44v16 */
    /* JADX WARN: Type inference failed for: r44v17, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r44v18 */
    /* JADX WARN: Type inference failed for: r44v19 */
    /* JADX WARN: Type inference failed for: r44v20 */
    /* JADX WARN: Type inference failed for: r44v21 */
    /* JADX WARN: Type inference failed for: r44v22 */
    /* JADX WARN: Type inference failed for: r44v23, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r44v24 */
    /* JADX WARN: Type inference failed for: r44v25 */
    /* JADX WARN: Type inference failed for: r44v26 */
    /* JADX WARN: Type inference failed for: r44v3 */
    /* JADX WARN: Type inference failed for: r44v4 */
    /* JADX WARN: Type inference failed for: r44v42 */
    /* JADX WARN: Type inference failed for: r44v43 */
    /* JADX WARN: Type inference failed for: r44v44 */
    /* JADX WARN: Type inference failed for: r44v45 */
    /* JADX WARN: Type inference failed for: r44v46 */
    /* JADX WARN: Type inference failed for: r44v47 */
    /* JADX WARN: Type inference failed for: r44v48 */
    /* JADX WARN: Type inference failed for: r44v49 */
    /* JADX WARN: Type inference failed for: r44v5 */
    /* JADX WARN: Type inference failed for: r44v50 */
    /* JADX WARN: Type inference failed for: r44v51 */
    /* JADX WARN: Type inference failed for: r44v52 */
    /* JADX WARN: Type inference failed for: r44v53 */
    /* JADX WARN: Type inference failed for: r44v54 */
    /* JADX WARN: Type inference failed for: r44v55 */
    /* JADX WARN: Type inference failed for: r44v56 */
    /* JADX WARN: Type inference failed for: r44v57 */
    /* JADX WARN: Type inference failed for: r44v6 */
    /* JADX WARN: Type inference failed for: r44v7 */
    /* JADX WARN: Type inference failed for: r44v8 */
    /* JADX WARN: Type inference failed for: r44v9 */
    /* JADX WARN: Type inference failed for: r4v25, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r7v16, types: [gwa] */
    /* JADX WARN: Type inference failed for: r7v17, types: [gwa] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final ArrayList e0(String str, List list, List list2, Long l, Long l2, boolean z) throws Throwable {
        sbl sblVar;
        f4l f4lVar;
        String str2;
        String str3;
        String str4;
        ?? r44;
        Map map;
        f4l f4lVar2;
        Cursor cursor;
        Cursor cursor2;
        Map map2;
        List arrayList;
        ?? gwaVar;
        Iterator it;
        n6l n6lVar;
        n6l n6lVarE;
        String str5;
        Map map3;
        int iIntValue;
        Iterator it2;
        boolean zA;
        ?? r7;
        Map map4;
        Map map5;
        Integer num;
        kkk kkkVar;
        ?? r45;
        Map map6;
        int iU;
        yfl yflVar;
        boolean z2;
        ?? r10;
        String str6;
        ?? r2;
        ?? r46;
        Map map7;
        ?? r47;
        Map map8;
        ?? r48;
        ?? r49;
        Map map9;
        ?? r410;
        ?? r411;
        List arrayList2;
        boolean z3;
        boolean z4;
        sbl sblVar2;
        Map map10;
        boolean z5;
        wzk wzkVarI0;
        f4l f4lVar3;
        String str7;
        ?? r11;
        String str8;
        f4l f4lVar4;
        String str9;
        Cursor cursorQuery;
        Map map11;
        Map map12;
        Map map13;
        Iterator it3;
        Map map14;
        Map map15;
        Integer num2;
        r7l r7lVar;
        BitSet bitSet;
        BitSet bitSet2;
        ve0 ve0Var;
        r7l r7lVar2;
        List<v2l> list3;
        int i;
        String str10;
        Iterator it4;
        t7l t7lVar;
        Iterator it5;
        i6l i6lVar;
        Long lValueOf;
        String str11;
        ?? ve0Var2;
        SQLiteDatabase sQLiteDatabaseS0;
        ?? r12;
        Cursor cursorRawQuery;
        ?? r0;
        ve0 ve0Var3;
        Iterator it6;
        Integer num3;
        r7l r7lVar3;
        List list4;
        ?? r19;
        Iterator it7;
        f4l f4lVar5;
        Integer numValueOf;
        List list5;
        List arrayList3;
        ve0 ve0Var4;
        int i2;
        Cursor cursor3;
        Cursor cursorQuery2;
        List arrayList4;
        ual.m(str);
        ual.p(list);
        ual.p(list2);
        this.v = str;
        this.w = new HashSet();
        this.x = new ve0();
        this.y = l;
        this.z = l2;
        f4l f4lVar6 = (f4l) this.q;
        zrk zrkVar = f4lVar6.v;
        zrk zrkVar2 = f4lVar6.v;
        boolean zJ0 = zrkVar.j0(null, z0l.o1);
        String str12 = "current_results";
        String str13 = "Database error querying filters. appId";
        sbl sblVar3 = this.t;
        if (zJ0) {
            sblVar = sblVar3;
            f4lVar = f4lVar6;
            str2 = "current_results";
            str3 = "Database error querying filters. appId";
            str4 = "audience_id";
            r44 = str;
        } else {
            Iterator it8 = list.iterator();
            while (true) {
                if (!it8.hasNext()) {
                    z3 = false;
                    break;
                }
                if ("_s".equals(((n6l) it8.next()).y())) {
                    z3 = true;
                    break;
                }
            }
            wqk.a();
            boolean zJ1 = zrkVar.j0(this.v, z0l.C0);
            wqk.a();
            boolean z6 = false;
            boolean z7 = false;
            z = false;
            z = false;
            boolean z8 = false;
            z6 = false;
            boolean zJ2 = zrkVar.j0(this.v, z0l.B0);
            if (z3) {
                wzk wzkVarI1 = sblVar3.i0();
                String str14 = this.v;
                wzkVarI1.b0();
                wzkVarI1.P();
                ual.m(str14);
                ContentValues contentValues = new ContentValues();
                z4 = z3;
                contentValues.put("current_session_count", (Integer) 0);
                try {
                    sblVar2 = sblVar3;
                    try {
                        wzkVarI1.S0().update("events", contentValues, "app_id = ?", new String[]{str14});
                    } catch (SQLiteException e) {
                        e = e;
                        ((f4l) wzkVarI1.q).d().x.c(k2l.d0(str14), e, "Error resetting session-scoped event counts. appId");
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    sblVar2 = sblVar3;
                }
            } else {
                z4 = z3;
                sblVar2 = sblVar3;
            }
            Map map16 = Collections.EMPTY_MAP;
            if (zJ2 && zJ1) {
                wzk wzkVarI2 = sblVar2.i0();
                f4l f4lVar7 = (f4l) wzkVarI2.q;
                String str15 = this.v;
                ual.m(str15);
                ve0 ve0Var5 = new ve0();
                try {
                    String[] strArr = {str15};
                    cursorQuery2 = wzkVarI2.S0().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", strArr, null, null, null);
                    try {
                        if (cursorQuery2.moveToFirst()) {
                            while (true) {
                                try {
                                    v2l v2lVar = (v2l) ((t2l) ybl.L0(v2l.F(), cursorQuery2.getBlob(1))).e();
                                    if (v2lVar.z()) {
                                        Integer numValueOf2 = Integer.valueOf(cursorQuery2.getInt(z8 ? 1 : 0));
                                        List list6 = (List) ve0Var5.get(numValueOf2);
                                        if (list6 == null) {
                                            arrayList4 = new ArrayList();
                                            ve0Var5.put(numValueOf2, arrayList4);
                                        } else {
                                            arrayList4 = list6;
                                        }
                                        arrayList4.add(v2lVar);
                                    } else {
                                        cursorQuery2 = cursorQuery2;
                                    }
                                } catch (IOException e3) {
                                    cursorQuery2 = cursorQuery2;
                                    f4lVar7.d().x.c(k2l.d0(str15), e3, "Failed to merge filter. appId");
                                }
                                try {
                                    try {
                                        if (!cursorQuery2.moveToNext()) {
                                            break;
                                        }
                                        cursorQuery2 = cursorQuery2;
                                        z8 = false;
                                    } catch (SQLiteException e4) {
                                        e = e4;
                                        f4lVar7.d().x.c(k2l.d0(str15), e, "Database error querying filters. appId");
                                        map16 = Collections.EMPTY_MAP;
                                        z7 = z8;
                                        z6 = z8;
                                        if (cursorQuery2 != null) {
                                            cursorQuery2.close();
                                            z6 = z7;
                                        }
                                        map10 = map16;
                                        z5 = z6;
                                        wzkVarI0 = sblVar2.i0();
                                        f4lVar3 = (f4l) wzkVarI0.q;
                                        str7 = this.v;
                                        wzkVarI0.b0();
                                        wzkVarI0.P();
                                        ual.m(str7);
                                        try {
                                            cursorQuery = wzkVarI0.S0().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str7}, null, null, null);
                                            try {
                                                try {
                                                    if (cursorQuery.moveToFirst()) {
                                                        ve0Var4 = new ve0();
                                                        str8 = "audience_id";
                                                        while (true) {
                                                            try {
                                                                i2 = cursorQuery.getInt(0);
                                                                try {
                                                                    ve0Var4.put(Integer.valueOf(i2), (r7l) ((p7l) ybl.L0(r7l.B(), cursorQuery.getBlob(1))).e());
                                                                    f4lVar4 = f4lVar3;
                                                                    str9 = str7;
                                                                } catch (IOException e5) {
                                                                    f4lVar4 = f4lVar3;
                                                                    str9 = str7;
                                                                    try {
                                                                        f4lVar3.d().x.d("Failed to merge filter results. appId, audienceId, error", k2l.d0(str9), Integer.valueOf(i2), e5);
                                                                    } catch (SQLiteException e6) {
                                                                        e = e6;
                                                                        cursorQuery = cursorQuery;
                                                                        f4lVar4.d().x.c(k2l.d0(str9), e, "Database error querying filter results. appId");
                                                                        map11 = Collections.EMPTY_MAP;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        map12 = map11;
                                                                        if (map12.isEmpty()) {
                                                                            f4lVar = f4lVar6;
                                                                            str2 = "current_results";
                                                                        } else {
                                                                            HashSet hashSet = new HashSet(map12.keySet());
                                                                            if (z4) {
                                                                                String str16 = this.v;
                                                                                wzk wzkVarI3 = sblVar2.i0();
                                                                                str11 = this.v;
                                                                                wzkVarI3.b0();
                                                                                wzkVarI3.P();
                                                                                ual.m(str11);
                                                                                ve0Var2 = new ve0();
                                                                                sQLiteDatabaseS0 = wzkVarI3.S0();
                                                                                try {
                                                                                    try {
                                                                                        cursorRawQuery = sQLiteDatabaseS0.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str11, str11});
                                                                                        try {
                                                                                            if (cursorRawQuery.moveToFirst()) {
                                                                                                do {
                                                                                                    numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                                                    list5 = (List) ve0Var2.get(numValueOf);
                                                                                                    if (list5 == null) {
                                                                                                        arrayList3 = new ArrayList();
                                                                                                        ve0Var2.put(numValueOf, arrayList3);
                                                                                                    } else {
                                                                                                        arrayList3 = list5;
                                                                                                    }
                                                                                                    arrayList3.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                                                } while (cursorRawQuery.moveToNext());
                                                                                            } else {
                                                                                                ve0Var2 = Collections.EMPTY_MAP;
                                                                                            }
                                                                                        } catch (SQLiteException e7) {
                                                                                            e = e7;
                                                                                            ((f4l) wzkVarI3.q).d().x.c(k2l.d0(str11), e, "Database error querying scoped filters. appId");
                                                                                            ve0Var2 = Collections.EMPTY_MAP;
                                                                                            r0 = ve0Var2;
                                                                                            if (cursorRawQuery != null) {
                                                                                            }
                                                                                            ual.m(str16);
                                                                                            ve0Var3 = new ve0();
                                                                                            if (!map12.isEmpty()) {
                                                                                                it6 = map12.keySet().iterator();
                                                                                                while (it6.hasNext()) {
                                                                                                    num3 = (Integer) it6.next();
                                                                                                    num3.getClass();
                                                                                                    r7lVar3 = (r7l) map12.get(num3);
                                                                                                    list4 = (List) r0.get(num3);
                                                                                                    if (list4 != null) {
                                                                                                    }
                                                                                                    r19 = r0;
                                                                                                    it7 = it6;
                                                                                                    f4lVar5 = f4lVar6;
                                                                                                    ve0Var3.put(num3, r7lVar3);
                                                                                                    r0 = r19;
                                                                                                    str12 = str12;
                                                                                                    it6 = it7;
                                                                                                    f4lVar6 = f4lVar5;
                                                                                                }
                                                                                            }
                                                                                            f4lVar = f4lVar6;
                                                                                            str2 = str12;
                                                                                            map13 = ve0Var3;
                                                                                            it3 = hashSet.iterator();
                                                                                            map15 = map10;
                                                                                            map14 = map13;
                                                                                            while (it3.hasNext()) {
                                                                                                num2 = (Integer) it3.next();
                                                                                                num2.getClass();
                                                                                                r7lVar = (r7l) map14.get(num2);
                                                                                                bitSet = new BitSet();
                                                                                                bitSet2 = new BitSet();
                                                                                                ve0Var = new ve0();
                                                                                                if (r7lVar != null) {
                                                                                                    it5 = r7lVar.x().iterator();
                                                                                                    while (it5.hasNext()) {
                                                                                                        i6lVar = (i6l) it5.next();
                                                                                                        if (i6lVar.t()) {
                                                                                                            r7l r7lVar4 = r7lVar;
                                                                                                            Integer numValueOf3 = Integer.valueOf(i6lVar.u());
                                                                                                            if (i6lVar.v()) {
                                                                                                                lValueOf = Long.valueOf(i6lVar.w());
                                                                                                            } else {
                                                                                                                lValueOf = null;
                                                                                                            }
                                                                                                            ve0Var.put(numValueOf3, lValueOf);
                                                                                                            r7lVar = r7lVar4;
                                                                                                            it5 = it5;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                r7lVar2 = r7lVar;
                                                                                                ve0 ve0Var6 = new ve0();
                                                                                                if (r7lVar2 != null) {
                                                                                                    it4 = r7lVar2.z().iterator();
                                                                                                    while (it4.hasNext()) {
                                                                                                        it4 = it4;
                                                                                                        t7lVar = (t7l) it4.next();
                                                                                                        if (!t7lVar.t()) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                Map map17 = map14;
                                                                                                Iterator it9 = it3;
                                                                                                if (r7lVar2 != null) {
                                                                                                    i = 0;
                                                                                                    while (i < (r7lVar2.u() << 6)) {
                                                                                                        if (ybl.F0((rok) r7lVar2.t(), i)) {
                                                                                                            str10 = str13;
                                                                                                            f4lVar.d().F.c(num2, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                                                            bitSet2.set(i);
                                                                                                            if (ybl.F0((rok) r7lVar2.v(), i)) {
                                                                                                                bitSet.set(i);
                                                                                                            }
                                                                                                            i++;
                                                                                                            str13 = str10;
                                                                                                        } else {
                                                                                                            str10 = str13;
                                                                                                        }
                                                                                                        ve0Var.remove(Integer.valueOf(i));
                                                                                                        i++;
                                                                                                        str13 = str10;
                                                                                                    }
                                                                                                }
                                                                                                String str17 = str13;
                                                                                                r7l r7lVar5 = (r7l) map12.get(num2);
                                                                                                if (!zJ2) {
                                                                                                }
                                                                                                this.x.put(num2, new yfl(this, this.v, r7lVar5, bitSet, bitSet2, ve0Var, ve0Var6));
                                                                                                map15 = map15;
                                                                                                map12 = map12;
                                                                                                str13 = str17;
                                                                                                map14 = map17;
                                                                                                it3 = it9;
                                                                                                sblVar2 = sblVar2;
                                                                                            }
                                                                                            str3 = str13;
                                                                                            sblVar = sblVar2;
                                                                                            str4 = str8;
                                                                                            r44 = z5;
                                                                                            if (!list.isEmpty()) {
                                                                                                gwaVar = new gwa(this);
                                                                                                ?? ve0Var7 = new ve0();
                                                                                                it = list.iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    n6lVar = (n6l) it.next();
                                                                                                    n6lVarE = gwaVar.e(this.v, n6lVar);
                                                                                                    if (n6lVarE != null) {
                                                                                                        tsk tskVarN0 = sblVar.i0().N0(this.v, n6lVar, n6lVarE.y());
                                                                                                        sblVar.i0().z0("events", tskVarN0);
                                                                                                        if (zrkVar2.j0(null, z0l.o1)) {
                                                                                                            continue;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            String str18 = str3;
                                                                                            if (zrkVar2.j0(null, z0l.o1)) {
                                                                                            }
                                                                                            return new ArrayList();
                                                                                        }
                                                                                    } catch (SQLiteException e8) {
                                                                                        e = e8;
                                                                                        cursorRawQuery = null;
                                                                                    } catch (Throwable th) {
                                                                                        th = th;
                                                                                        r12 = 0;
                                                                                        if (r12 != 0) {
                                                                                            r12.close();
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                    cursorRawQuery.close();
                                                                                    r0 = ve0Var2;
                                                                                    ual.m(str16);
                                                                                    ve0Var3 = new ve0();
                                                                                    if (!map12.isEmpty()) {
                                                                                        it6 = map12.keySet().iterator();
                                                                                        while (it6.hasNext()) {
                                                                                            num3 = (Integer) it6.next();
                                                                                            num3.getClass();
                                                                                            r7lVar3 = (r7l) map12.get(num3);
                                                                                            list4 = (List) r0.get(num3);
                                                                                            if (list4 != null) {
                                                                                            }
                                                                                            r19 = r0;
                                                                                            it7 = it6;
                                                                                            f4lVar5 = f4lVar6;
                                                                                            ve0Var3.put(num3, r7lVar3);
                                                                                            r0 = r19;
                                                                                            str12 = str12;
                                                                                            it6 = it7;
                                                                                            f4lVar6 = f4lVar5;
                                                                                        }
                                                                                    }
                                                                                    f4lVar = f4lVar6;
                                                                                    str2 = str12;
                                                                                    map13 = ve0Var3;
                                                                                } catch (Throwable th2) {
                                                                                    th = th2;
                                                                                    r12 = sQLiteDatabaseS0;
                                                                                }
                                                                            } else {
                                                                                f4lVar = f4lVar6;
                                                                                str2 = "current_results";
                                                                                map13 = map12;
                                                                            }
                                                                            it3 = hashSet.iterator();
                                                                            map15 = map10;
                                                                            map14 = map13;
                                                                            while (it3.hasNext()) {
                                                                                num2 = (Integer) it3.next();
                                                                                num2.getClass();
                                                                                r7lVar = (r7l) map14.get(num2);
                                                                                bitSet = new BitSet();
                                                                                bitSet2 = new BitSet();
                                                                                ve0Var = new ve0();
                                                                                if (r7lVar != null) {
                                                                                    it5 = r7lVar.x().iterator();
                                                                                    while (it5.hasNext()) {
                                                                                        i6lVar = (i6l) it5.next();
                                                                                        if (i6lVar.t()) {
                                                                                            r7l r7lVar6 = r7lVar;
                                                                                            Integer numValueOf4 = Integer.valueOf(i6lVar.u());
                                                                                            if (i6lVar.v()) {
                                                                                                lValueOf = Long.valueOf(i6lVar.w());
                                                                                            } else {
                                                                                                lValueOf = null;
                                                                                            }
                                                                                            ve0Var.put(numValueOf4, lValueOf);
                                                                                            r7lVar = r7lVar6;
                                                                                            it5 = it5;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                r7lVar2 = r7lVar;
                                                                                ve0 ve0Var8 = new ve0();
                                                                                if (r7lVar2 != null) {
                                                                                    it4 = r7lVar2.z().iterator();
                                                                                    while (it4.hasNext()) {
                                                                                        it4 = it4;
                                                                                        t7lVar = (t7l) it4.next();
                                                                                        if (!t7lVar.t()) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Map map18 = map14;
                                                                                Iterator it10 = it3;
                                                                                if (r7lVar2 != null) {
                                                                                    i = 0;
                                                                                    while (i < (r7lVar2.u() << 6)) {
                                                                                        if (ybl.F0((rok) r7lVar2.t(), i)) {
                                                                                            str10 = str13;
                                                                                            f4lVar.d().F.c(num2, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                                            bitSet2.set(i);
                                                                                            if (ybl.F0((rok) r7lVar2.v(), i)) {
                                                                                                bitSet.set(i);
                                                                                            }
                                                                                            i++;
                                                                                            str13 = str10;
                                                                                        } else {
                                                                                            str10 = str13;
                                                                                        }
                                                                                        ve0Var.remove(Integer.valueOf(i));
                                                                                        i++;
                                                                                        str13 = str10;
                                                                                    }
                                                                                }
                                                                                String str19 = str13;
                                                                                r7l r7lVar7 = (r7l) map12.get(num2);
                                                                                if (!zJ2) {
                                                                                }
                                                                                this.x.put(num2, new yfl(this, this.v, r7lVar7, bitSet, bitSet2, ve0Var, ve0Var8));
                                                                                map15 = map15;
                                                                                map12 = map12;
                                                                                str13 = str19;
                                                                                map14 = map18;
                                                                                it3 = it10;
                                                                                sblVar2 = sblVar2;
                                                                            }
                                                                        }
                                                                        str3 = str13;
                                                                        sblVar = sblVar2;
                                                                        str4 = str8;
                                                                        r44 = z5;
                                                                        if (!list.isEmpty()) {
                                                                            gwaVar = new gwa(this);
                                                                            ?? ve0Var9 = new ve0();
                                                                            it = list.iterator();
                                                                            while (it.hasNext()) {
                                                                                n6lVar = (n6l) it.next();
                                                                                n6lVarE = gwaVar.e(this.v, n6lVar);
                                                                                if (n6lVarE != null) {
                                                                                    tsk tskVarN1 = sblVar.i0().N0(this.v, n6lVar, n6lVarE.y());
                                                                                    sblVar.i0().z0("events", tskVarN1);
                                                                                    if (zrkVar2.j0(null, z0l.o1)) {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        String str110 = str3;
                                                                        if (zrkVar2.j0(null, z0l.o1)) {
                                                                        }
                                                                        return new ArrayList();
                                                                    }
                                                                }
                                                                try {
                                                                    if (!cursorQuery.moveToNext()) {
                                                                        break;
                                                                    }
                                                                    f4lVar3 = f4lVar4;
                                                                    str7 = str9;
                                                                    cursorQuery = cursorQuery;
                                                                } catch (SQLiteException e9) {
                                                                    e = e9;
                                                                    f4lVar4.d().x.c(k2l.d0(str9), e, "Database error querying filter results. appId");
                                                                    map11 = Collections.EMPTY_MAP;
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                    map12 = map11;
                                                                }
                                                            } catch (SQLiteException e10) {
                                                                e = e10;
                                                                f4lVar4 = f4lVar3;
                                                                str9 = str7;
                                                                cursorQuery = cursorQuery;
                                                                f4lVar4.d().x.c(k2l.d0(str9), e, "Database error querying filter results. appId");
                                                                map11 = Collections.EMPTY_MAP;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                map12 = map11;
                                                                if (map12.isEmpty()) {
                                                                    f4lVar = f4lVar6;
                                                                    str2 = "current_results";
                                                                } else {
                                                                    HashSet hashSet2 = new HashSet(map12.keySet());
                                                                    if (z4) {
                                                                        String str111 = this.v;
                                                                        wzk wzkVarI4 = sblVar2.i0();
                                                                        str11 = this.v;
                                                                        wzkVarI4.b0();
                                                                        wzkVarI4.P();
                                                                        ual.m(str11);
                                                                        ve0Var2 = new ve0();
                                                                        sQLiteDatabaseS0 = wzkVarI4.S0();
                                                                        cursorRawQuery = sQLiteDatabaseS0.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str11, str11});
                                                                        if (cursorRawQuery.moveToFirst()) {
                                                                            do {
                                                                                numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                                list5 = (List) ve0Var2.get(numValueOf);
                                                                                if (list5 == null) {
                                                                                    arrayList3 = new ArrayList();
                                                                                    ve0Var2.put(numValueOf, arrayList3);
                                                                                } else {
                                                                                    arrayList3 = list5;
                                                                                }
                                                                                arrayList3.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                            } while (cursorRawQuery.moveToNext());
                                                                        } else {
                                                                            ve0Var2 = Collections.EMPTY_MAP;
                                                                        }
                                                                        cursorRawQuery.close();
                                                                        r0 = ve0Var2;
                                                                        ual.m(str111);
                                                                        ve0Var3 = new ve0();
                                                                        if (!map12.isEmpty()) {
                                                                            it6 = map12.keySet().iterator();
                                                                            while (it6.hasNext()) {
                                                                                num3 = (Integer) it6.next();
                                                                                num3.getClass();
                                                                                r7lVar3 = (r7l) map12.get(num3);
                                                                                list4 = (List) r0.get(num3);
                                                                                if (list4 != null) {
                                                                                }
                                                                                r19 = r0;
                                                                                it7 = it6;
                                                                                f4lVar5 = f4lVar6;
                                                                                ve0Var3.put(num3, r7lVar3);
                                                                                r0 = r19;
                                                                                str12 = str12;
                                                                                it6 = it7;
                                                                                f4lVar6 = f4lVar5;
                                                                            }
                                                                        }
                                                                        f4lVar = f4lVar6;
                                                                        str2 = str12;
                                                                        map13 = ve0Var3;
                                                                    } else {
                                                                        f4lVar = f4lVar6;
                                                                        str2 = "current_results";
                                                                        map13 = map12;
                                                                    }
                                                                    it3 = hashSet2.iterator();
                                                                    map15 = map10;
                                                                    map14 = map13;
                                                                    while (it3.hasNext()) {
                                                                        num2 = (Integer) it3.next();
                                                                        num2.getClass();
                                                                        r7lVar = (r7l) map14.get(num2);
                                                                        bitSet = new BitSet();
                                                                        bitSet2 = new BitSet();
                                                                        ve0Var = new ve0();
                                                                        if (r7lVar != null) {
                                                                            it5 = r7lVar.x().iterator();
                                                                            while (it5.hasNext()) {
                                                                                i6lVar = (i6l) it5.next();
                                                                                if (i6lVar.t()) {
                                                                                    r7l r7lVar8 = r7lVar;
                                                                                    Integer numValueOf5 = Integer.valueOf(i6lVar.u());
                                                                                    if (i6lVar.v()) {
                                                                                        lValueOf = Long.valueOf(i6lVar.w());
                                                                                    } else {
                                                                                        lValueOf = null;
                                                                                    }
                                                                                    ve0Var.put(numValueOf5, lValueOf);
                                                                                    r7lVar = r7lVar8;
                                                                                    it5 = it5;
                                                                                }
                                                                            }
                                                                        }
                                                                        r7lVar2 = r7lVar;
                                                                        ve0 ve0Var10 = new ve0();
                                                                        if (r7lVar2 != null) {
                                                                            it4 = r7lVar2.z().iterator();
                                                                            while (it4.hasNext()) {
                                                                                it4 = it4;
                                                                                t7lVar = (t7l) it4.next();
                                                                                if (!t7lVar.t()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        Map map19 = map14;
                                                                        Iterator it11 = it3;
                                                                        if (r7lVar2 != null) {
                                                                            i = 0;
                                                                            while (i < (r7lVar2.u() << 6)) {
                                                                                if (ybl.F0((rok) r7lVar2.t(), i)) {
                                                                                    str10 = str13;
                                                                                    f4lVar.d().F.c(num2, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                                    bitSet2.set(i);
                                                                                    if (ybl.F0((rok) r7lVar2.v(), i)) {
                                                                                        bitSet.set(i);
                                                                                    }
                                                                                    i++;
                                                                                    str13 = str10;
                                                                                } else {
                                                                                    str10 = str13;
                                                                                }
                                                                                ve0Var.remove(Integer.valueOf(i));
                                                                                i++;
                                                                                str13 = str10;
                                                                            }
                                                                        }
                                                                        String str112 = str13;
                                                                        r7l r7lVar9 = (r7l) map12.get(num2);
                                                                        if (!zJ2) {
                                                                        }
                                                                        this.x.put(num2, new yfl(this, this.v, r7lVar9, bitSet, bitSet2, ve0Var, ve0Var10));
                                                                        map15 = map15;
                                                                        map12 = map12;
                                                                        str13 = str112;
                                                                        map14 = map19;
                                                                        it3 = it11;
                                                                        sblVar2 = sblVar2;
                                                                    }
                                                                }
                                                                str3 = str13;
                                                                sblVar = sblVar2;
                                                                str4 = str8;
                                                                r44 = z5;
                                                                if (!list.isEmpty()) {
                                                                    gwaVar = new gwa(this);
                                                                    ?? ve0Var11 = new ve0();
                                                                    it = list.iterator();
                                                                    while (it.hasNext()) {
                                                                        n6lVar = (n6l) it.next();
                                                                        n6lVarE = gwaVar.e(this.v, n6lVar);
                                                                        if (n6lVarE != null) {
                                                                            tsk tskVarN2 = sblVar.i0().N0(this.v, n6lVar, n6lVarE.y());
                                                                            sblVar.i0().z0("events", tskVarN2);
                                                                            if (zrkVar2.j0(null, z0l.o1)) {
                                                                                continue;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                String str113 = str3;
                                                                if (zrkVar2.j0(null, z0l.o1)) {
                                                                }
                                                                return new ArrayList();
                                                            }
                                                        }
                                                        cursorQuery.close();
                                                        map12 = ve0Var4;
                                                    } else {
                                                        map11 = Collections.EMPTY_MAP;
                                                        cursorQuery.close();
                                                        str8 = "audience_id";
                                                        map12 = map11;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    strArr = cursorQuery;
                                                    r11 = strArr;
                                                    if (r11 != 0) {
                                                        r11.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (SQLiteException e11) {
                                                e = e11;
                                                str8 = "audience_id";
                                            }
                                            if (map12.isEmpty()) {
                                                f4lVar = f4lVar6;
                                                str2 = "current_results";
                                            } else {
                                                HashSet hashSet3 = new HashSet(map12.keySet());
                                                if (z4) {
                                                    String str114 = this.v;
                                                    wzk wzkVarI5 = sblVar2.i0();
                                                    str11 = this.v;
                                                    wzkVarI5.b0();
                                                    wzkVarI5.P();
                                                    ual.m(str11);
                                                    ve0Var2 = new ve0();
                                                    sQLiteDatabaseS0 = wzkVarI5.S0();
                                                    cursorRawQuery = sQLiteDatabaseS0.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str11, str11});
                                                    if (cursorRawQuery.moveToFirst()) {
                                                        do {
                                                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                            list5 = (List) ve0Var2.get(numValueOf);
                                                            if (list5 == null) {
                                                                arrayList3 = new ArrayList();
                                                                ve0Var2.put(numValueOf, arrayList3);
                                                            } else {
                                                                arrayList3 = list5;
                                                            }
                                                            arrayList3.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                        } while (cursorRawQuery.moveToNext());
                                                    } else {
                                                        ve0Var2 = Collections.EMPTY_MAP;
                                                    }
                                                    cursorRawQuery.close();
                                                    r0 = ve0Var2;
                                                    ual.m(str114);
                                                    ve0Var3 = new ve0();
                                                    if (!map12.isEmpty()) {
                                                        it6 = map12.keySet().iterator();
                                                        while (it6.hasNext()) {
                                                            num3 = (Integer) it6.next();
                                                            num3.getClass();
                                                            r7lVar3 = (r7l) map12.get(num3);
                                                            list4 = (List) r0.get(num3);
                                                            if (list4 != null) {
                                                            }
                                                            r19 = r0;
                                                            it7 = it6;
                                                            f4lVar5 = f4lVar6;
                                                            ve0Var3.put(num3, r7lVar3);
                                                            r0 = r19;
                                                            str12 = str12;
                                                            it6 = it7;
                                                            f4lVar6 = f4lVar5;
                                                        }
                                                    }
                                                    f4lVar = f4lVar6;
                                                    str2 = str12;
                                                    map13 = ve0Var3;
                                                } else {
                                                    f4lVar = f4lVar6;
                                                    str2 = "current_results";
                                                    map13 = map12;
                                                }
                                                it3 = hashSet3.iterator();
                                                map15 = map10;
                                                map14 = map13;
                                                while (it3.hasNext()) {
                                                    num2 = (Integer) it3.next();
                                                    num2.getClass();
                                                    r7lVar = (r7l) map14.get(num2);
                                                    bitSet = new BitSet();
                                                    bitSet2 = new BitSet();
                                                    ve0Var = new ve0();
                                                    if (r7lVar != null) {
                                                        it5 = r7lVar.x().iterator();
                                                        while (it5.hasNext()) {
                                                            i6lVar = (i6l) it5.next();
                                                            if (i6lVar.t()) {
                                                                r7l r7lVar10 = r7lVar;
                                                                Integer numValueOf6 = Integer.valueOf(i6lVar.u());
                                                                if (i6lVar.v()) {
                                                                    lValueOf = Long.valueOf(i6lVar.w());
                                                                } else {
                                                                    lValueOf = null;
                                                                }
                                                                ve0Var.put(numValueOf6, lValueOf);
                                                                r7lVar = r7lVar10;
                                                                it5 = it5;
                                                            }
                                                        }
                                                    }
                                                    r7lVar2 = r7lVar;
                                                    ve0 ve0Var12 = new ve0();
                                                    if (r7lVar2 != null) {
                                                        it4 = r7lVar2.z().iterator();
                                                        while (it4.hasNext()) {
                                                            it4 = it4;
                                                            t7lVar = (t7l) it4.next();
                                                            if (!t7lVar.t()) {
                                                            }
                                                        }
                                                    }
                                                    Map map110 = map14;
                                                    Iterator it12 = it3;
                                                    if (r7lVar2 != null) {
                                                        i = 0;
                                                        while (i < (r7lVar2.u() << 6)) {
                                                            if (ybl.F0((rok) r7lVar2.t(), i)) {
                                                                str10 = str13;
                                                                f4lVar.d().F.c(num2, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                bitSet2.set(i);
                                                                if (ybl.F0((rok) r7lVar2.v(), i)) {
                                                                    bitSet.set(i);
                                                                }
                                                                i++;
                                                                str13 = str10;
                                                            } else {
                                                                str10 = str13;
                                                            }
                                                            ve0Var.remove(Integer.valueOf(i));
                                                            i++;
                                                            str13 = str10;
                                                        }
                                                    }
                                                    String str115 = str13;
                                                    r7l r7lVar11 = (r7l) map12.get(num2);
                                                    if (!zJ2) {
                                                    }
                                                    this.x.put(num2, new yfl(this, this.v, r7lVar11, bitSet, bitSet2, ve0Var, ve0Var12));
                                                    map15 = map15;
                                                    map12 = map12;
                                                    str13 = str115;
                                                    map14 = map110;
                                                    it3 = it12;
                                                    sblVar2 = sblVar2;
                                                }
                                            }
                                            str3 = str13;
                                            sblVar = sblVar2;
                                            str4 = str8;
                                            r44 = z5;
                                            if (!list.isEmpty()) {
                                                gwaVar = new gwa(this);
                                                ?? ve0Var13 = new ve0();
                                                it = list.iterator();
                                                while (it.hasNext()) {
                                                    n6lVar = (n6l) it.next();
                                                    n6lVarE = gwaVar.e(this.v, n6lVar);
                                                    if (n6lVarE != null) {
                                                        tsk tskVarN3 = sblVar.i0().N0(this.v, n6lVar, n6lVarE.y());
                                                        sblVar.i0().z0("events", tskVarN3);
                                                        if (zrkVar2.j0(null, z0l.o1)) {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            }
                                            String str116 = str3;
                                            if (zrkVar2.j0(null, z0l.o1)) {
                                            }
                                            return new ArrayList();
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    cursor3 = cursorQuery2;
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                    throw th;
                                }
                            }
                            cursorQuery2.close();
                            map10 = ve0Var5;
                            z5 = z8;
                        } else {
                            cursorQuery2 = cursorQuery2;
                            cursorQuery2.close();
                            z6 = z7;
                            map10 = map16;
                            z5 = z6;
                        }
                    } catch (SQLiteException e12) {
                        e = e12;
                        cursorQuery2 = cursorQuery2;
                    } catch (Throwable th6) {
                        th = th6;
                        cursorQuery2 = cursorQuery2;
                        cursor3 = cursorQuery2;
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e13) {
                    e = e13;
                    cursorQuery2 = null;
                } catch (Throwable th7) {
                    th = th7;
                    cursor3 = null;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    throw th;
                }
            } else {
                map10 = map16;
                z5 = z6;
            }
            wzkVarI0 = sblVar2.i0();
            f4lVar3 = (f4l) wzkVarI0.q;
            str7 = this.v;
            wzkVarI0.b0();
            wzkVarI0.P();
            ual.m(str7);
            try {
                cursorQuery = wzkVarI0.S0().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str7}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    map11 = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    str8 = "audience_id";
                    map12 = map11;
                } else {
                    ve0Var4 = new ve0();
                    str8 = "audience_id";
                    while (true) {
                        i2 = cursorQuery.getInt(0);
                        ve0Var4.put(Integer.valueOf(i2), (r7l) ((p7l) ybl.L0(r7l.B(), cursorQuery.getBlob(1))).e());
                        f4lVar4 = f4lVar3;
                        str9 = str7;
                        if (!cursorQuery.moveToNext()) {
                            break;
                            break;
                        }
                        f4lVar3 = f4lVar4;
                        str7 = str9;
                        cursorQuery = cursorQuery;
                    }
                    cursorQuery.close();
                    map12 = ve0Var4;
                }
            } catch (SQLiteException e14) {
                e = e14;
                str8 = "audience_id";
                f4lVar4 = f4lVar3;
                str9 = str7;
                cursorQuery = null;
            } catch (Throwable th8) {
                th = th8;
                r11 = 0;
                if (r11 != 0) {
                    r11.close();
                }
                throw th;
            }
            if (map12.isEmpty()) {
                f4lVar = f4lVar6;
                str2 = "current_results";
            } else {
                HashSet hashSet4 = new HashSet(map12.keySet());
                if (z4) {
                    String str117 = this.v;
                    wzk wzkVarI6 = sblVar2.i0();
                    str11 = this.v;
                    wzkVarI6.b0();
                    wzkVarI6.P();
                    ual.m(str11);
                    ve0Var2 = new ve0();
                    sQLiteDatabaseS0 = wzkVarI6.S0();
                    cursorRawQuery = sQLiteDatabaseS0.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str11, str11});
                    if (cursorRawQuery.moveToFirst()) {
                        do {
                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                            list5 = (List) ve0Var2.get(numValueOf);
                            if (list5 == null) {
                                arrayList3 = new ArrayList();
                                ve0Var2.put(numValueOf, arrayList3);
                            } else {
                                arrayList3 = list5;
                            }
                            arrayList3.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                        } while (cursorRawQuery.moveToNext());
                    } else {
                        ve0Var2 = Collections.EMPTY_MAP;
                    }
                    cursorRawQuery.close();
                    r0 = ve0Var2;
                    ual.m(str117);
                    ve0Var3 = new ve0();
                    if (!map12.isEmpty()) {
                        it6 = map12.keySet().iterator();
                        while (it6.hasNext()) {
                            num3 = (Integer) it6.next();
                            num3.getClass();
                            r7lVar3 = (r7l) map12.get(num3);
                            list4 = (List) r0.get(num3);
                            if (list4 != null || list4.isEmpty()) {
                                r19 = r0;
                                it7 = it6;
                                f4lVar5 = f4lVar6;
                                ve0Var3.put(num3, r7lVar3);
                                r0 = r19;
                                str12 = str12;
                                it6 = it7;
                                f4lVar6 = f4lVar5;
                            } else {
                                ?? r110 = r0;
                                it7 = it6;
                                List listH0 = sblVar2.l0().H0((rok) r7lVar3.v(), list4);
                                if (listH0.isEmpty()) {
                                    r0 = r110;
                                    it6 = it7;
                                } else {
                                    p7l p7lVar = (p7l) r7lVar3.k();
                                    p7lVar.i();
                                    p7lVar.c();
                                    ((r7l) p7lVar.t).F(listH0);
                                    List listH1 = sblVar2.l0().H0((rok) r7lVar3.t(), list4);
                                    p7lVar.h();
                                    p7lVar.c();
                                    ((r7l) p7lVar.t).D(listH1);
                                    ArrayList arrayList5 = new ArrayList();
                                    Iterator it13 = r7lVar3.x().iterator();
                                    while (it13.hasNext()) {
                                        Iterator it14 = it13;
                                        i6l i6lVar2 = (i6l) it13.next();
                                        f4l f4lVar8 = f4lVar6;
                                        if (!list4.contains(Integer.valueOf(i6lVar2.u()))) {
                                            arrayList5.add(i6lVar2);
                                        }
                                        it13 = it14;
                                        f4lVar6 = f4lVar8;
                                    }
                                    f4lVar5 = f4lVar6;
                                    p7lVar.j();
                                    p7lVar.c();
                                    ((r7l) p7lVar.t).H(arrayList5);
                                    ArrayList arrayList6 = new ArrayList();
                                    for (t7l t7lVar2 : r7lVar3.z()) {
                                        if (!list4.contains(Integer.valueOf(t7lVar2.u()))) {
                                            arrayList6.add(t7lVar2);
                                        }
                                    }
                                    p7lVar.k();
                                    p7lVar.c();
                                    ((r7l) p7lVar.t).J(arrayList6);
                                    ve0Var3.put(num3, (r7l) p7lVar.e());
                                    r19 = r110;
                                    r0 = r19;
                                    str12 = str12;
                                    it6 = it7;
                                    f4lVar6 = f4lVar5;
                                }
                            }
                        }
                    }
                    f4lVar = f4lVar6;
                    str2 = str12;
                    map13 = ve0Var3;
                } else {
                    f4lVar = f4lVar6;
                    str2 = "current_results";
                    map13 = map12;
                }
                it3 = hashSet4.iterator();
                map15 = map10;
                map14 = map13;
                while (it3.hasNext()) {
                    num2 = (Integer) it3.next();
                    num2.getClass();
                    r7lVar = (r7l) map14.get(num2);
                    bitSet = new BitSet();
                    bitSet2 = new BitSet();
                    ve0Var = new ve0();
                    if (r7lVar != null && r7lVar.y() != 0) {
                        it5 = r7lVar.x().iterator();
                        while (it5.hasNext()) {
                            i6lVar = (i6l) it5.next();
                            if (i6lVar.t()) {
                                r7l r7lVar12 = r7lVar;
                                Integer numValueOf7 = Integer.valueOf(i6lVar.u());
                                if (i6lVar.v()) {
                                    lValueOf = Long.valueOf(i6lVar.w());
                                } else {
                                    lValueOf = null;
                                }
                                ve0Var.put(numValueOf7, lValueOf);
                                r7lVar = r7lVar12;
                                it5 = it5;
                            }
                        }
                    }
                    r7lVar2 = r7lVar;
                    ve0 ve0Var14 = new ve0();
                    if (r7lVar2 != null && r7lVar2.A() != 0) {
                        it4 = r7lVar2.z().iterator();
                        while (it4.hasNext()) {
                            it4 = it4;
                            t7lVar = (t7l) it4.next();
                            if (!t7lVar.t() && t7lVar.w() > 0) {
                                ve0Var14.put(Integer.valueOf(t7lVar.u()), Long.valueOf(t7lVar.x(t7lVar.w() - 1)));
                                map14 = map14;
                                it3 = it3;
                            }
                        }
                    }
                    Map map111 = map14;
                    Iterator it15 = it3;
                    if (r7lVar2 != null) {
                        i = 0;
                        while (i < (r7lVar2.u() << 6)) {
                            if (ybl.F0((rok) r7lVar2.t(), i)) {
                                str10 = str13;
                                f4lVar.d().F.c(num2, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                bitSet2.set(i);
                                if (ybl.F0((rok) r7lVar2.v(), i)) {
                                    bitSet.set(i);
                                }
                                i++;
                                str13 = str10;
                            } else {
                                str10 = str13;
                            }
                            ve0Var.remove(Integer.valueOf(i));
                            i++;
                            str13 = str10;
                        }
                    }
                    String str118 = str13;
                    r7l r7lVar13 = (r7l) map12.get(num2);
                    if (!zJ2 && zJ1 && (list3 = (List) map15.get(num2)) != null && this.z != null && this.y != null) {
                        for (v2l v2lVar2 : list3) {
                            int iU2 = v2lVar2.u();
                            r7l r7lVar14 = r7lVar13;
                            long jLongValue = this.z.longValue() / 1000;
                            if (v2lVar2.C()) {
                                jLongValue = this.y.longValue() / 1000;
                            }
                            Integer numValueOf8 = Integer.valueOf(iU2);
                            if (ve0Var.containsKey(numValueOf8)) {
                                ve0Var.put(numValueOf8, Long.valueOf(jLongValue));
                            }
                            if (ve0Var14.containsKey(numValueOf8)) {
                                ve0Var14.put(numValueOf8, Long.valueOf(jLongValue));
                            }
                            r7lVar13 = r7lVar14;
                        }
                    }
                    this.x.put(num2, new yfl(this, this.v, r7lVar13, bitSet, bitSet2, ve0Var, ve0Var14));
                    map15 = map15;
                    map12 = map12;
                    str13 = str118;
                    map14 = map111;
                    it3 = it15;
                    sblVar2 = sblVar2;
                }
            }
            str3 = str13;
            sblVar = sblVar2;
            str4 = str8;
            r44 = z5;
        }
        if (!list.isEmpty()) {
            gwaVar = new gwa(this);
            ?? ve0Var15 = new ve0();
            it = list.iterator();
            while (it.hasNext()) {
                n6lVar = (n6l) it.next();
                n6lVarE = gwaVar.e(this.v, n6lVar);
                if (n6lVarE != null) {
                    tsk tskVarN4 = sblVar.i0().N0(this.v, n6lVar, n6lVarE.y());
                    sblVar.i0().z0("events", tskVarN4);
                    if (zrkVar2.j0(null, z0l.o1) && !z) {
                        long j = tskVarN4.c;
                        String strY = n6lVarE.y();
                        Map map20 = (Map) ve0Var15.get(strY);
                        if (map20 == null) {
                            wzk wzkVarI7 = sblVar.i0();
                            f4l f4lVar9 = (f4l) wzkVarI7.q;
                            String str20 = this.v;
                            wzkVarI7.b0();
                            wzkVarI7.P();
                            ual.m(str20);
                            ual.m(strY);
                            ve0 ve0Var16 = new ve0();
                            try {
                                ?? Query = wzkVarI7.S0().query("event_filters", new String[]{str4, "data"}, "app_id=? AND event_name=?", new String[]{str20, strY}, null, null, null);
                                try {
                                    try {
                                        if (Query.moveToFirst()) {
                                            str6 = str20;
                                            Query = Query;
                                            r48 = r44;
                                            while (true) {
                                                try {
                                                    try {
                                                        v2l v2lVar3 = (v2l) ((t2l) ybl.L0(v2l.F(), Query.getBlob(1))).e();
                                                        Integer numValueOf9 = Integer.valueOf(Query.getInt(0));
                                                        List list7 = (List) ve0Var16.get(numValueOf9);
                                                        if (list7 == null) {
                                                            r48 = Query;
                                                            try {
                                                                arrayList2 = new ArrayList();
                                                                ve0Var16.put(numValueOf9, arrayList2);
                                                                r411 = r48;
                                                            } catch (SQLiteException e15) {
                                                                e = e15;
                                                                r2 = r48;
                                                                r46 = r48;
                                                                try {
                                                                    str5 = str3;
                                                                    f4lVar9.d().x.c(k2l.d0(str6), e, str5);
                                                                    map7 = Collections.EMPTY_MAP;
                                                                    map8 = map7;
                                                                    r47 = r46;
                                                                    if (r2 != 0) {
                                                                        r2.close();
                                                                        map8 = map7;
                                                                        r47 = r46;
                                                                    }
                                                                } catch (Throwable th9) {
                                                                    th = th9;
                                                                    r10 = r2;
                                                                    if (r10 != 0) {
                                                                        r10.close();
                                                                    }
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                r10 = r48;
                                                                if (r10 != 0) {
                                                                    r10.close();
                                                                }
                                                                throw th;
                                                            }
                                                        } else {
                                                            r411 = Query;
                                                            arrayList2 = list7;
                                                        }
                                                        arrayList2.add(v2lVar3);
                                                        r410 = r411;
                                                    } catch (IOException e16) {
                                                        r410 = Query;
                                                        f4lVar9.d().x.c(k2l.d0(str6), e16, "Failed to merge filter. appId");
                                                    }
                                                    if (!r410.moveToNext()) {
                                                        break;
                                                    }
                                                    Query = r410;
                                                    r48 = r410;
                                                } catch (SQLiteException e17) {
                                                    e = e17;
                                                    r48 = Query;
                                                    r2 = r48;
                                                    r46 = r48;
                                                    str5 = str3;
                                                    f4lVar9.d().x.c(k2l.d0(str6), e, str5);
                                                    map7 = Collections.EMPTY_MAP;
                                                    map8 = map7;
                                                    r47 = r46;
                                                    if (r2 != 0) {
                                                        r2.close();
                                                        map8 = map7;
                                                        r47 = r46;
                                                    }
                                                    ve0Var15.put(strY, map8);
                                                    map3 = map8;
                                                    r44 = r47;
                                                    for (Integer num4 : map3.keySet()) {
                                                        iIntValue = num4.intValue();
                                                        if (this.w.contains(num4)) {
                                                            f4lVar.d().F.b("Skipping failed audience ID", num4);
                                                        } else {
                                                            it2 = ((List) map3.get(num4)).iterator();
                                                            zA = true;
                                                            map4 = map3;
                                                            r7 = gwaVar;
                                                            while (true) {
                                                                if (it2.hasNext()) {
                                                                    map5 = map4;
                                                                    r44 = r7;
                                                                    num = num4;
                                                                    break;
                                                                }
                                                                v2l v2lVar4 = (v2l) it2.next();
                                                                r45 = r7;
                                                                num = num4;
                                                                map6 = map4;
                                                                kkkVar = new kkk(this, this.v, iIntValue, v2lVar4, (byte) 0);
                                                                Long l3 = this.y;
                                                                Long l4 = this.z;
                                                                iU = v2lVar4.u();
                                                                yflVar = (yfl) this.x.get(num);
                                                                if (yflVar == null) {
                                                                    z2 = false;
                                                                } else {
                                                                    z2 = yflVar.d.get(iU);
                                                                }
                                                                zA = kkkVar.a(l3, l4, n6lVarE, j, tskVarN4, z2);
                                                                if (zA) {
                                                                    this.w.add(num);
                                                                    map5 = map6;
                                                                    r44 = r45;
                                                                    break;
                                                                }
                                                                f0(num).a(kkkVar);
                                                                num4 = num;
                                                                map4 = map6;
                                                                r7 = r45;
                                                            }
                                                            if (!zA) {
                                                                this.w.add(num);
                                                            }
                                                            gwaVar = r44;
                                                            map3 = map5;
                                                        }
                                                    }
                                                    str3 = str5;
                                                }
                                            }
                                            r410.close();
                                            map9 = ve0Var16;
                                            r49 = r410;
                                        } else {
                                            ?? r412 = Query;
                                            Map map21 = Collections.EMPTY_MAP;
                                            r412.close();
                                            map9 = map21;
                                            r49 = r412;
                                        }
                                        str5 = str3;
                                        map8 = map9;
                                        r47 = r49;
                                    } catch (SQLiteException e18) {
                                        e = e18;
                                        str6 = str20;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    r48 = Query;
                                }
                            } catch (SQLiteException e19) {
                                e = e19;
                                str6 = str20;
                                r2 = 0;
                                r46 = r44;
                            } catch (Throwable th12) {
                                th = th12;
                                r10 = 0;
                            }
                            ve0Var15.put(strY, map8);
                            map3 = map8;
                            r44 = r47;
                        } else {
                            str5 = str3;
                            map3 = map20;
                            r44 = r44;
                        }
                        while (r17.hasNext()) {
                            iIntValue = num4.intValue();
                            if (this.w.contains(num4)) {
                                f4lVar.d().F.b("Skipping failed audience ID", num4);
                            } else {
                                it2 = ((List) map3.get(num4)).iterator();
                                zA = true;
                                map4 = map3;
                                r7 = gwaVar;
                                while (true) {
                                    if (it2.hasNext()) {
                                        map5 = map4;
                                        r44 = r7;
                                        num = num4;
                                        break;
                                    }
                                    v2l v2lVar5 = (v2l) it2.next();
                                    r45 = r7;
                                    num = num4;
                                    map6 = map4;
                                    kkkVar = new kkk(this, this.v, iIntValue, v2lVar5, (byte) 0);
                                    Long l5 = this.y;
                                    Long l6 = this.z;
                                    iU = v2lVar5.u();
                                    yflVar = (yfl) this.x.get(num);
                                    if (yflVar == null) {
                                        z2 = false;
                                    } else {
                                        z2 = yflVar.d.get(iU);
                                    }
                                    zA = kkkVar.a(l5, l6, n6lVarE, j, tskVarN4, z2);
                                    if (zA) {
                                        this.w.add(num);
                                        map5 = map6;
                                        r44 = r45;
                                        break;
                                    }
                                    f0(num).a(kkkVar);
                                    num4 = num;
                                    map4 = map6;
                                    r7 = r45;
                                }
                                if (!zA) {
                                    this.w.add(num);
                                }
                                gwaVar = r44;
                                map3 = map5;
                            }
                        }
                        str3 = str5;
                    }
                }
            }
        }
        String str119 = str3;
        if (!zrkVar2.j0(null, z0l.o1) || z) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            ve0 ve0Var17 = new ve0();
            Iterator it16 = list2.iterator();
            rrf rrfVar = ve0Var17;
            while (it16.hasNext()) {
                e8l e8lVar = (e8l) it16.next();
                String strV = e8lVar.v();
                Map map22 = (Map) rrfVar.get(strV);
                if (map22 == null) {
                    wzk wzkVarI8 = sblVar.i0();
                    f4l f4lVar10 = (f4l) wzkVarI8.q;
                    String str21 = this.v;
                    wzkVarI8.b0();
                    wzkVarI8.P();
                    ual.m(str21);
                    ual.m(strV);
                    ve0 ve0Var18 = new ve0();
                    try {
                        Cursor cursorQuery3 = wzkVarI8.S0().query("property_filters", new String[]{str4, "data"}, "app_id=? AND property_name=?", new String[]{str21, strV}, null, null, null);
                        try {
                            try {
                                if (cursorQuery3.moveToFirst()) {
                                    while (true) {
                                        try {
                                            i3l i3lVar = (i3l) ((g3l) ybl.L0(i3l.B(), cursorQuery3.getBlob(1))).e();
                                            Integer numValueOf10 = Integer.valueOf(cursorQuery3.getInt(0));
                                            List list8 = (List) ve0Var18.get(numValueOf10);
                                            if (list8 == null) {
                                                arrayList = new ArrayList();
                                                ve0Var18.put(numValueOf10, arrayList);
                                            } else {
                                                arrayList = list8;
                                            }
                                            arrayList.add(i3lVar);
                                        } catch (IOException e20) {
                                            f4lVar10.d().x.c(k2l.d0(str21), e20, "Failed to merge filter");
                                        }
                                        try {
                                            if (!cursorQuery3.moveToNext()) {
                                                break;
                                            }
                                            it16 = it16;
                                        } catch (SQLiteException e21) {
                                            e = e21;
                                            cursor2 = cursorQuery3;
                                            try {
                                                f4lVar10.d().x.c(k2l.d0(str21), e, str119);
                                                Map map23 = Collections.EMPTY_MAP;
                                                map2 = map23;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                    map2 = map23;
                                                }
                                            } catch (Throwable th13) {
                                                th = th13;
                                                cursor = cursor2;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                    cursorQuery3.close();
                                    map2 = ve0Var18;
                                } else {
                                    it16 = it16;
                                    Map map24 = Collections.EMPTY_MAP;
                                    cursorQuery3.close();
                                    map2 = map24;
                                }
                            } catch (Throwable th14) {
                                th = th14;
                                cursor = cursorQuery3;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e22) {
                            e = e22;
                            it16 = it16;
                        }
                    } catch (SQLiteException e23) {
                        e = e23;
                        it16 = it16;
                        cursor2 = null;
                    } catch (Throwable th15) {
                        th = th15;
                        cursor = null;
                    }
                    rrfVar.put(strV, map2);
                    map = map2;
                } else {
                    it16 = it16;
                    map = map22;
                }
                Map map25 = map;
                rrf rrfVar2 = rrfVar;
                for (Integer num5 : map.keySet()) {
                    int iIntValue2 = num5.intValue();
                    if (this.w.contains(num5)) {
                        f4lVar.d().F.b("Skipping failed audience ID", num5);
                        break;
                    }
                    Iterator it17 = ((List) map25.get(num5)).iterator();
                    boolean zB = true;
                    Map map26 = map25;
                    rrf rrfVar3 = rrfVar2;
                    while (true) {
                        if (it17.hasNext()) {
                            i3l i3lVar2 = (i3l) it17.next();
                            if (Log.isLoggable(f4lVar.d().f0(), 2)) {
                                f4lVar2 = f4lVar;
                                f4lVar.d().F.d("Evaluating filter. audience, filter, property", num5, i3lVar2.t() ? Integer.valueOf(i3lVar2.u()) : null, f4lVar2.B.c(i3lVar2.v()));
                                f4lVar2.d().F.b("Filter definition", sblVar.l0().C0(i3lVar2));
                            } else {
                                f4lVar2 = f4lVar;
                            }
                            if (!i3lVar2.t() || i3lVar2.u() > 256) {
                                f4lVar2.d().A.c(k2l.d0(this.v), String.valueOf(i3lVar2.t() ? Integer.valueOf(i3lVar2.u()) : null), "Invalid property filter ID. appId, id");
                                this.w.add(num5);
                                f4lVar = f4lVar2;
                                map25 = map26;
                                rrfVar2 = rrfVar3;
                            } else {
                                int i3 = iIntValue2;
                                kkk kkkVar2 = new kkk(this, this.v, i3, i3lVar2, (byte) 1);
                                Long l7 = this.y;
                                Long l8 = this.z;
                                int iU3 = i3lVar2.u();
                                yfl yflVar2 = (yfl) this.x.get(num5);
                                zB = kkkVar2.b(l7, l8, e8lVar, yflVar2 == null ? false : yflVar2.d.get(iU3));
                                if (zB) {
                                    f0(num5).a(kkkVar2);
                                    iIntValue2 = i3;
                                    f4lVar = f4lVar2;
                                    map26 = map26;
                                    rrfVar3 = rrfVar3;
                                } else {
                                    this.w.add(num5);
                                    map26 = map26;
                                    rrfVar3 = rrfVar3;
                                }
                            }
                        } else {
                            map26 = map26;
                            rrfVar3 = rrfVar3;
                            f4lVar2 = f4lVar;
                        }
                        if (!zB) {
                            this.w.add(num5);
                        }
                        f4lVar = f4lVar2;
                        map25 = map26;
                        rrfVar2 = rrfVar3;
                    }
                }
                it16 = it16;
                rrfVar = rrfVar2;
            }
        }
        ArrayList arrayList7 = new ArrayList();
        qe0<Integer> qe0Var = (qe0) this.x.keySet();
        qe0Var.removeAll(this.w);
        for (Integer num6 : qe0Var) {
            int iIntValue3 = num6.intValue();
            yfl yflVar3 = (yfl) this.x.get(num6);
            ual.p(yflVar3);
            u5l u5lVarB = yflVar3.b(iIntValue3);
            arrayList7.add(u5lVarB);
            wzk wzkVarI9 = sblVar.i0();
            f4l f4lVar11 = (f4l) wzkVarI9.q;
            String str22 = this.v;
            r7l r7lVarV = u5lVarB.v();
            wzkVarI9.b0();
            wzkVarI9.P();
            ual.m(str22);
            ual.p(r7lVarV);
            byte[] bArrA = r7lVarV.a();
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("app_id", str22);
            contentValues2.put(str4, num6);
            String str23 = str2;
            contentValues2.put(str23, bArrA);
            try {
                if (wzkVarI9.S0().insertWithOnConflict("audience_filter_values", null, contentValues2, 5) == -1) {
                    f4lVar11.d().x.b("Failed to insert filter results (got -1). appId", k2l.d0(str22));
                }
            } catch (SQLiteException e24) {
                f4lVar11.d().x.c(k2l.d0(str22), e24, "Error storing filter results. appId");
            }
            str2 = str23;
        }
        return arrayList7;
    }

    public final yfl f0(Integer num) {
        if (this.x.containsKey(num)) {
            return (yfl) this.x.get(num);
        }
        yfl yflVar = new yfl(this, this.v);
        this.x.put(num, yflVar);
        return yflVar;
    }
}
