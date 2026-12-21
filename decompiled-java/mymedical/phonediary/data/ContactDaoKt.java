package com.mymedical.phonediary.data;

import kotlin.Metadata;

/* compiled from: ContactDao.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0002"}, d2 = {"CONTACT_FILTER", "", "app_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ContactDaoKt {
    public static final String CONTACT_FILTER = "(display_name LIKE :namePattern ESCAPE '\\' OR (:digits != '' AND phone_number LIKE '%' || :digits || '%'))";
}
