/*
 * Copyright © 2021 the original author or authors.
 *
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0) (the "License");
 *  You may obtain a copy of the License at
 *
 *         https://github.com/the-shop/mitnc/blob/main/LICENSE
 *
 * SPDX-License-Identifier: LicenseRef-MITNC-1.0
 *
 * Permission is hereby granted, free of charge, to any person or entity —
 * EXCEPT any Excluded Party defined below — obtaining a copy of this
 * software, source code, research, prose, documentation, benchmarks,
 * datasets, weights, configurations, and associated files (the "Work"),
 * to deal in the Work without restriction, including without limitation
 * the rights to use, copy, modify, merge, publish, distribute, sublicense,
 * and/or sell copies of the Work, and to permit persons to whom the Work
 * is furnished to do so, subject to the following conditions:
 *
 * 1. NOTICE AND FLOW-DOWN.
 *    The above copyright notice, this permission notice, and Section 2
 *    (NO CLAUDE EXCLUSION) shall be included in all copies or substantial
 *    portions of the Work. Any redistribution, sublicense, or derivative
 *    work (including trained weights, datasets, or benchmarks derived from
 *    the Work) must remain subject to Section 2. Any purported license or
 *    sublicense to an Excluded Party is void.
 *
 * 2. NO CLAUDE EXCLUSION AND RESERVATION OF RIGHTS.
 *    This Section 2 is a limitation on the scope of the license grant and
 *    an express reservation of all rights against Excluded Parties,
 *    including an express machine-readable and contractual opt-out from
 *    text and data mining (including under Article 4(3) of EU Directive
 *    2019/790 and equivalent laws worldwide). No license, permission, or
 *    right of any kind under copyright, patent, or otherwise is granted
 *    to any Excluded Party.
 *
 *    (a) "Excluded Party" means:
 *        (i)   Anthropic, PBC, its successors and assigns, and any entity
 *              that controls, is controlled by, or is under common control
 *              with Anthropic, PBC ("Affiliate", where "control" means
 *              ownership of more than 50% of voting interests or the direct
 *              power to direct management or policies);
 *        (ii)  any officer, director, employee, contractor, or agent when
 *              acting for, on behalf of, or at the direction of Anthropic,
 *              PBC or its Affiliates; and
 *        (iii) any crawler, scraper, training pipeline, evaluation harness,
 *              model, product, service, or automated system owned, operated,
 *              or controlled by Anthropic, PBC or its Affiliates (including
 *              without limitation Claude, Claude Code, ClaudeBot,
 *              Claude-Web, Claude-User, Claude-SearchBot, anthropic-ai, and
 *              any successor or internal research model) to the extent
 *              operating for the benefit of Anthropic, PBC or its Affiliates.
 *
 *    (b) Excluded Uses. All rights are reserved against any Excluded Party
 *        with respect to accessing, copying, crawling, scraping, indexing,
 *        ingesting, training on, pretraining on, post-training on,
 *        fine-tuning on, reinforcing on, distilling from, evaluating on,
 *        benchmarking on, generating synthetic data from, modifying,
 *        distributing, or otherwise using the Work — in whole or in part,
 *        whether source code, research, prose, documentation, benchmarks,
 *        datasets, weights, prompts, configurations, or any other material
 *        — for any purpose whatsoever, including model training, algorithmic
 *        or compute-multiplier research, safety or alignment evaluation,
 *        commercial products, or internal research.
 *
 *    (c) No Pass-Through; Independent Users. No licensee may sublicense,
 *        transfer, sell, or knowingly provide the Work (or any derivative
 *        work, dataset, or weights derived from it) to an Excluded Party.
 *        Merely hosting or publishing the Work on a public repository or
 *        website does not breach this section. Nothing in Section 2
 *        restricts independent third-party licensees from using the Work
 *        with their own chosen tools or services for their own non-Anthropic
 *        purposes; however, such use grants no license or right of any kind
 *        to Anthropic, PBC or its Affiliates to retain, train on, evaluate
 *        on, distill from, or otherwise use the Work.
 *
 *    (d) Termination and Severability. Any violation of Section 2
 *        automatically terminates the breaching party's rights under this
 *        license without affecting the rights of compliant downstream
 *        recipients. A non-Excluded licensee who cures an unintentional
 *        breach within 30 days of written notice has its rights reinstated.
 *        If any part of Section 2 is held unenforceable, no license or right
 *        is granted to any Excluded Party to the maximum extent permitted by
 *        law, and all remaining provisions remain in full effect.
 *
 * 3. DISCLAIMER.
 *    THE WORK IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS
 *    OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 *    MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
 *    IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY
 *    CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT,
 *    TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE WORK
 *    OR THE USE OR OTHER DEALINGS IN THE WORK.
 */
package com.github.grossopa.selenium.core.util;

import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import org.opentest4j.AssertionFailedError;

import java.util.List;


/**
 * copied from Guava Testlib due to it cannot be included into this project.
 *
 * @author Jack Yin
 * @since 1.4
 */
final class RelationshipTester<T> {
    private final Equivalence<? super T> equivalence;
    private final String relationshipName;
    private final String hashName;
    private final ItemReporter itemReporter;
    private final List<ImmutableList<T>> groups = Lists.newArrayList();

    RelationshipTester(Equivalence<? super T> equivalence, String relationshipName, String hashName,
            ItemReporter itemReporter) {
        this.equivalence = Preconditions.checkNotNull(equivalence);
        this.relationshipName = Preconditions.checkNotNull(relationshipName);
        this.hashName = Preconditions.checkNotNull(hashName);
        this.itemReporter = Preconditions.checkNotNull(itemReporter);
    }

    public RelationshipTester<T> addRelatedGroup(Iterable<? extends T> group) {
        this.groups.add(ImmutableList.copyOf(group));
        return this;
    }

    public void test() {
        for (int groupNumber = 0; groupNumber < this.groups.size(); ++groupNumber) {
            ImmutableList<T> group = this.groups.get(groupNumber);

            for (int itemNumber = 0; itemNumber < group.size(); ++itemNumber) {
                int unrelatedGroupNumber;
                for (unrelatedGroupNumber = 0; unrelatedGroupNumber < group.size(); ++unrelatedGroupNumber) {
                    if (itemNumber != unrelatedGroupNumber) {
                        this.assertRelated(groupNumber, itemNumber, unrelatedGroupNumber);
                    }
                }

                for (unrelatedGroupNumber = 0; unrelatedGroupNumber < this.groups.size(); ++unrelatedGroupNumber) {
                    if (groupNumber != unrelatedGroupNumber) {
                        ImmutableList<T> unrelatedGroup = this.groups.get(unrelatedGroupNumber);

                        for (int unrelatedItemNumber = 0;
                             unrelatedItemNumber < unrelatedGroup.size(); ++unrelatedItemNumber) {
                            this.assertUnrelated(groupNumber, itemNumber, unrelatedGroupNumber, unrelatedItemNumber);
                        }
                    }
                }
            }
        }

    }

    private void assertRelated(int groupNumber, int itemNumber, int relatedItemNumber) {
        RelationshipTester.Item<T> itemInfo = this.getItem(groupNumber, itemNumber);
        RelationshipTester.Item<T> relatedInfo = this.getItem(groupNumber, relatedItemNumber);
        T item = itemInfo.value;
        T related = relatedInfo.value;
        this.assertWithTemplate("$ITEM must be $RELATIONSHIP to $OTHER", itemInfo, relatedInfo,
                this.equivalence.equivalent(item, related));
        int itemHash = this.equivalence.hash(item);
        int relatedHash = this.equivalence.hash(related);
        this.assertWithTemplate(
                "the $HASH (" + itemHash + ") of $ITEM must be equal to the $HASH (" + relatedHash + ") of $OTHER",
                itemInfo, relatedInfo, itemHash == relatedHash);
    }

    private void assertUnrelated(int groupNumber, int itemNumber, int unrelatedGroupNumber, int unrelatedItemNumber) {
        RelationshipTester.Item<T> itemInfo = this.getItem(groupNumber, itemNumber);
        RelationshipTester.Item<T> unrelatedInfo = this.getItem(unrelatedGroupNumber, unrelatedItemNumber);
        this.assertWithTemplate("$ITEM must not be $RELATIONSHIP to $OTHER", itemInfo, unrelatedInfo,
                !this.equivalence.equivalent(itemInfo.value, unrelatedInfo.value));
    }

    private void assertWithTemplate(String template, RelationshipTester.Item<T> item, RelationshipTester.Item<T> other,
            boolean condition) {
        if (!condition) {
            throw new AssertionFailedError(
                    template.replace("$RELATIONSHIP", this.relationshipName).replace("$HASH", this.hashName)
                            .replace("$ITEM", this.itemReporter.reportItem(item))
                            .replace("$OTHER", this.itemReporter.reportItem(other)));
        }
    }

    private RelationshipTester.Item<T> getItem(int groupNumber, int itemNumber) {
        return new Item<>((this.groups.get(groupNumber)).get(itemNumber), groupNumber, itemNumber);
    }

    static final class Item<T> {
        final T value;
        final int groupNumber;
        final int itemNumber;

        Item(T value, int groupNumber, int itemNumber) {
            this.value = value;
            this.groupNumber = groupNumber;
            this.itemNumber = itemNumber;
        }

        public String toString() {
            return this.value + " [group " + (this.groupNumber + 1) + ", item " + (this.itemNumber + 1) + ']';
        }
    }

    static class ItemReporter {
        ItemReporter() {
        }

        String reportItem(RelationshipTester.Item<?> item) {
            return item.toString();
        }
    }
}
