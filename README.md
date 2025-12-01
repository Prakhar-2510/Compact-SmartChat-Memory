# Compact-SmartChat-Memory
Custom Spring AI compact memory chat advisor

**# Problem Statement:**

Traditioal AI models uses default advisors which uses sliding window approacehs. Once the threshold exchange of messages exchange
between the user & model is reached, the older messages are simply discarded.

# Solution:

With this solution approach, as soon as the messages are reached to 80% of their threshold limit, the messages are summarized
and converted into one single message so that the model & user doesn't lose track of previous messages. In this way, the 
context of whole conversation is saved while the model answer your queries keeping in track of all your previous conversations without losing them.


